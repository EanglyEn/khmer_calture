package com.eangly.khmer_calture.testing

import com.eangly.khmer_calture.data.model.AppStyle
import com.eangly.khmer_calture.data.model.ColorTheme
import com.eangly.khmer_calture.data.model.TextSize
import com.eangly.khmer_calture.data.model.ThemeMode
import com.eangly.khmer_calture.data.repository.CurrentDate
import com.eangly.khmer_calture.data.repository.ProgressRepository
import com.eangly.khmer_calture.data.repository.RecentlyViewedRepository
import com.eangly.khmer_calture.data.repository.SettingsRepository
import com.eangly.khmer_calture.data.repository.WishlistRepository
import com.eangly.khmer_calture.reminders.FestivalReminders
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/** In-memory wishlist, standing in for the DataStore-backed singleton. */
class FakeWishlistRepository(initial: Set<String> = emptySet()) : WishlistRepository {
    private val ids = MutableStateFlow(initial)
    override val wishlistIds: StateFlow<Set<String>> = ids

    override suspend fun toggleWishlist(itemId: String) {
        ids.value = if (itemId in ids.value) ids.value - itemId else ids.value + itemId
    }
}

/** A fixed "today", so date-dependent results are predictable. */
class FixedCurrentDate(private val month: Int, private val dayOfYear: Int = 1) : CurrentDate {
    override fun month(): Int = month
    override fun dayOfYear(): Int = dayOfYear
}

/** In-memory settings, standing in for the DataStore-backed singleton. */
class FakeSettingsRepository(
    initial: ColorTheme = ColorTheme.Default,
    initialStyle: AppStyle = AppStyle.Default,
) : SettingsRepository {
    private val theme = MutableStateFlow(initial)
    private val style = MutableStateFlow(initialStyle)
    override val colorTheme: StateFlow<ColorTheme> = theme
    override val appStyle: StateFlow<AppStyle> = style

    override suspend fun setColorTheme(theme: ColorTheme) {
        this.theme.value = theme
    }

    override suspend fun setAppStyle(style: AppStyle) {
        this.style.value = style
    }

    private val reminders = MutableStateFlow(false)
    override val festivalReminders: StateFlow<Boolean> = reminders

    private val mode = MutableStateFlow(ThemeMode.Default)
    private val size = MutableStateFlow(TextSize.Default)
    override val themeMode: StateFlow<ThemeMode> = mode
    override val textSize: StateFlow<TextSize> = size

    override suspend fun setThemeMode(mode: ThemeMode) {
        this.mode.value = mode
    }

    override suspend fun setTextSize(size: TextSize) {
        this.size.value = size
    }

    override suspend fun setFestivalReminders(enabled: Boolean) {
        reminders.value = enabled
    }
}

/** Records scheduling instead of talking to WorkManager. */
class FakeFestivalReminders : FestivalReminders {
    var scheduled = false
        private set

    override fun scheduleAll() {
        scheduled = true
    }

    override fun cancelAll() {
        scheduled = false
    }
}

/** In-memory "recently viewed" list. */
class FakeRecentlyViewedRepository(initial: List<String> = emptyList()) : RecentlyViewedRepository {
    private val ids = MutableStateFlow(initial)
    override val recentIds: StateFlow<List<String>> = ids

    override suspend fun markViewed(itemId: String) {
        ids.value = RecentlyViewedRepository.updated(ids.value, itemId)
    }
}

/** In-memory learning progress. */
class FakeProgressRepository(initialLearned: Set<String> = emptySet()) : ProgressRepository {
    private val learned = MutableStateFlow(initialLearned)
    private val best = MutableStateFlow(0)
    override val learnedIds: StateFlow<Set<String>> = learned
    override val bestQuizScore: StateFlow<Int> = best

    override suspend fun toggleLearned(itemId: String) {
        learned.value = if (itemId in learned.value) learned.value - itemId else learned.value + itemId
    }

    override suspend fun recordQuizScore(score: Int) {
        if (score > best.value) best.value = score
    }
}
