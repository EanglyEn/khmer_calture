package com.eangly.khmer_calture.data.sync

import android.util.Log
import com.eangly.khmer_calture.data.account.AuthRepository
import com.eangly.khmer_calture.data.repository.ProgressRepository
import com.eangly.khmer_calture.data.repository.WishlistRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Keeps the wishlist, learned items and best quiz score in step between this phone and the
 * signed-in account. Nothing happens while signed out.
 *
 * - First sign-in on a phone: phone and account are combined, so nothing is lost on either side.
 * - Later starts: the account copy is used, unless this phone has changes that never reached it
 *   (e.g. made offline); then this phone's copy is sent up.
 * - While running: changes here are sent up; changes from another phone are applied here.
 */
@Singleton
class SyncManager @Inject constructor(
    private val auth: AuthRepository,
    private val cloud: CloudStore,
    private val wishlist: WishlistRepository,
    private val progress: ProgressRepository,
    private val state: SyncState,
) {
    private val local: Flow<UserData> = combine(
        wishlist.wishlistIds,
        progress.learnedIds,
        progress.bestQuizScore,
    ) { w, l, b -> UserData(w, l, b) }

    /** Starts following the signed-in user for as long as [scope] lives. */
    fun start(scope: CoroutineScope) {
        if (!auth.isAvailable) return
        scope.launch {
            auth.currentUser.map { it?.uid }.distinctUntilChanged().collectLatest { uid ->
                if (uid == null) {
                    // Next sign-in (maybe another account) combines instead of replacing.
                    state.setLastSyncedUid(null)
                } else {
                    try {
                        syncWhileSignedIn(uid)
                    } catch (e: CancellationException) {
                        // Signed out, switched account or the app is closing: stop quietly.
                        throw e
                    } catch (e: Exception) {
                        // E.g. offline at start, or Firestore rules not set up. Data on the phone is
                        // untouched; sync resumes on the next start or sign-in.
                        Log.w(TAG, "Sync stopped", e)
                    }
                }
            }
        }
    }

    @OptIn(FlowPreview::class)
    private suspend fun syncWhileSignedIn(uid: String) = coroutineScope {
        val deviceId = state.deviceId()
        val here = local.first()
        val account = cloud.read(uid)?.data
        val firstTimeHere = state.lastSyncedUid() != uid
        val start = SyncRules.startingData(here, account, firstTimeHere, state.hasUnsyncedChanges())

        if (start != here) applyHere(start)
        if (start != account) cloud.write(uid, start, deviceId)
        state.setLastSyncedUid(uid)
        state.setHasUnsyncedChanges(false)

        val lastSynced = MutableStateFlow(start)

        // Changes from another phone.
        launch {
            cloud.observe(uid).collect { copy ->
                if (copy != null && copy.writtenByDevice != deviceId && copy.data != lastSynced.value) {
                    lastSynced.value = copy.data
                    applyHere(copy.data)
                }
            }
        }
        // Changes on this phone.
        launch {
            local.distinctUntilChanged().debounce(DEBOUNCE_MS).collect { data ->
                if (data != lastSynced.value) {
                    state.setHasUnsyncedChanges(true)
                    lastSynced.value = data
                    cloud.write(uid, data, deviceId)
                    state.setHasUnsyncedChanges(false)
                }
            }
        }
    }

    private suspend fun applyHere(data: UserData) {
        wishlist.replaceAll(data.wishlist)
        progress.replaceAll(data.learned, data.bestQuizScore)
    }

    private companion object {
        const val TAG = "SyncManager"
        const val DEBOUNCE_MS = 1_000L
    }
}

/** The decisions sync makes, kept free of Android and Firebase so they are easy to test. */
object SyncRules {

    /** Everything from both sides; the higher quiz score. */
    fun combine(a: UserData, b: UserData) = UserData(
        wishlist = a.wishlist + b.wishlist,
        learned = a.learned + b.learned,
        bestQuizScore = maxOf(a.bestQuizScore, b.bestQuizScore),
    )

    /** Which data both sides should hold when sync starts. */
    fun startingData(here: UserData, account: UserData?, firstTimeHere: Boolean, unsyncedHere: Boolean): UserData = when {
        account == null -> here
        firstTimeHere -> combine(here, account)
        unsyncedHere -> here
        else -> account
    }
}
