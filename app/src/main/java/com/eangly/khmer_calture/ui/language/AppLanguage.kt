package com.eangly.khmer_calture.ui.language

import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat

/**
 * The app's own language, independent of the phone's. Uses Android's per-app language support:
 * the choice is saved (by the system on Android 13+, by AppCompat before that) and also appears in
 * Settings > Apps > Khmer Culture > Language on Android 13+. Changing it recreates the screen.
 */
enum class AppLanguage(val tag: String, val nativeName: String?) {
    /** Follow the phone's language. */
    SYSTEM("", null),
    ENGLISH("en", "English"),
    KHMER("km", "ខ្មែរ");

    companion object {
        fun current(): AppLanguage {
            val tag = AppCompatDelegate.getApplicationLocales().toLanguageTags().substringBefore('-')
            return entries.firstOrNull { it.tag.isNotEmpty() && it.tag == tag } ?: SYSTEM
        }

        fun apply(language: AppLanguage) {
            AppCompatDelegate.setApplicationLocales(
                if (language == SYSTEM) LocaleListCompat.getEmptyLocaleList()
                else LocaleListCompat.forLanguageTags(language.tag)
            )
        }
    }
}
