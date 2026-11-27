package com.eangly.khmer_calture.ui.navigation

enum class TopLevelDestination(
    val title: String,
    val khmerTitle: String,
    val destination: KhmerCultureDestination
) {
    CATEGORIES("Categories", "ជំពូក", KhmerCultureDestination.Categories),
    EXPLORER("Explorer", "ស្វែងយល់", KhmerCultureDestination.Explorer()),
    FESTIVALS("Festivals", "ពិធីបុណ្យ", KhmerCultureDestination.Festivals),
    PLAYER("Audio Player", "អ្នកលេងសំឡេង", KhmerCultureDestination.AudioPlayer());

    companion object {
        fun fromDestination(dest: KhmerCultureDestination): TopLevelDestination {
            return when (dest) {
                is KhmerCultureDestination.Categories -> CATEGORIES
                is KhmerCultureDestination.Explorer -> EXPLORER
                is KhmerCultureDestination.Festivals -> FESTIVALS
                is KhmerCultureDestination.AudioPlayer -> PLAYER
                is KhmerCultureDestination.Detail -> EXPLORER
            }
        }
    }
}
