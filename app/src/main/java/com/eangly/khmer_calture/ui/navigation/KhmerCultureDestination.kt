package com.eangly.khmer_calture.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface KhmerCultureDestination {
    @Serializable
    data object Categories : KhmerCultureDestination

    @Serializable
    data class Explorer(
        val categoryKey: String? = null,
        val initialQuery: String = ""
    ) : KhmerCultureDestination

    @Serializable
    data class Detail(
        val itemId: String
    ) : KhmerCultureDestination

    @Serializable
    data object Festivals : KhmerCultureDestination

    @Serializable
    data class AudioPlayer(
        val itemId: String? = null
    ) : KhmerCultureDestination
}
