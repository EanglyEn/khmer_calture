package com.eangly.khmer_calture.data.repository

import android.content.Context
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.data.model.CultureCategory
import com.eangly.khmer_calture.data.remote.ItemsApi
import com.eangly.khmer_calture.data.remote.ItemsJson
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ApiKhmerCultureRepository(
    private val api: ItemsApi,
    private val localPhotoIds: Set<String>,
) : KhmerCultureRepository {
    @Inject
    constructor(api: ItemsApi, @ApplicationContext context: Context) : this(
        api,
        context.assets.list("photos").orEmpty()
            .filter { it.endsWith(PHOTO_EXTENSION) }
            .map { it.removeSuffix(PHOTO_EXTENSION) }
            .toSet(),
    )

    private val mutex = Mutex()
    private var loaded: OfflineKhmerCultureRepository? = null

    override suspend fun load(): Boolean = current() != null

    private suspend fun current(): OfflineKhmerCultureRepository? = mutex.withLock {
        loaded ?: fetchItems()?.let { OfflineKhmerCultureRepository(it) }?.also { loaded = it }
    }

    private suspend fun fetchItems(): List<CulturalItem>? {
        val json = api.fetchItemsJson() ?: return null
        val items = runCatching { ItemsJson.parse(json) }.getOrNull()
        return items?.takeIf { it.isNotEmpty() }?.map(::withLocalPhoto)
    }

    private fun withLocalPhoto(item: CulturalItem): CulturalItem =
        if (item.id in localPhotoIds) item.copy(imageUrl = "$PHOTO_ASSETS${item.id}$PHOTO_EXTENSION") else item

    private fun <T> fromLoaded(empty: T, select: (OfflineKhmerCultureRepository) -> Flow<T>): Flow<T> = flow {
        val items = current()
        if (items == null) emit(empty) else emitAll(select(items))
    }

    override fun getAllItems(): Flow<List<CulturalItem>> = fromLoaded(emptyList()) { it.getAllItems() }

    override suspend fun getItemById(id: String): CulturalItem? = current()?.getItemById(id)

    override fun getItemsByCategory(category: CultureCategory): Flow<List<CulturalItem>> =
        fromLoaded(emptyList()) { it.getItemsByCategory(category) }

    override fun searchItems(query: String): Flow<List<CulturalItem>> =
        fromLoaded(emptyList()) { it.searchItems(query) }

    override fun getFeaturedItems(): Flow<List<CulturalItem>> = fromLoaded(emptyList()) { it.getFeaturedItems() }

    override fun getCategories(): List<CultureCategory> = CultureCategory.entries

    private companion object {
        const val PHOTO_ASSETS = "file:///android_asset/photos/"
        const val PHOTO_EXTENSION = ".webp"
    }
}
