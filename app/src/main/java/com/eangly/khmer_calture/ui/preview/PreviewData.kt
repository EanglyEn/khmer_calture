package com.eangly.khmer_calture.ui.preview

import android.content.res.Configuration
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.eangly.khmer_calture.data.model.CategoryDetails
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.data.model.CulturalLocation
import com.eangly.khmer_calture.data.model.CultureCategory
import com.eangly.khmer_calture.ui.theme.KhmerCultureTheme

@Preview(name = "Light", showBackground = true)
@Preview(name = "Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
annotation class ThemePreviews

@Composable
fun PreviewSurface(content: @Composable () -> Unit) {
    KhmerCultureTheme {
        Surface(color = MaterialTheme.colorScheme.surface, content = content)
    }
}

object PreviewData {
    val item = CulturalItem(
        id = "angkor_wat",
        title = "Angkor Wat",
        khmerTitle = "អង្គរវត្ត",
        category = CultureCategory.ARCHITECTURE,
        shortDescription = "The largest religious monument in the world, built in the 12th century.",
        description = "Angkor Wat was built by King Suryavarman II as a temple dedicated to Vishnu.",
        historicalEra = "12th century",
        location = CulturalLocation(
            name = "Angkor Archaeological Park",
            province = "Siem Reap",
            latitude = 13.4125,
            longitude = 103.867,
        ),
        imageUrl = "file:///android_asset/photos/angkor_wat.webp",
        significance = "A symbol of Cambodia, shown on the national flag.",
        isFeatured = true,
        details = CategoryDetails.Architecture(
            builtBy = "King Suryavarman II",
            architecturalStyle = "Classical Khmer",
            unescoStatus = "World Heritage Site (1992)",
            constructionPeriod = "1113–1150",
        ),
    )

    val items = listOf(
        item,
        item.copy(
            id = "apsara_dance",
            title = "Apsara Dance",
            khmerTitle = "របាំអប្សរា",
            category = CultureCategory.DANCE,
            shortDescription = "Classical court dance of celestial nymphs.",
            imageUrl = "file:///android_asset/photos/apsara_dance.webp",
            location = null,
            details = CategoryDetails.Dance(
                danceType = "Classical",
                costumeDetails = "Silk and gold headdress",
            ),
        ),
    )
}
