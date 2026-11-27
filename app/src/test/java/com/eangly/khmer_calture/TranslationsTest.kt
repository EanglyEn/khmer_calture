package com.eangly.khmer_calture

import org.junit.Assert.assertEquals
import org.junit.Test
import java.io.File

/** Catches a new English string being added without its Khmer translation (or the reverse). */
class TranslationsTest {

    private val nameRegex = Regex("""<(?:string|plurals|string-array) name="([^"]+)"""")

    // Unit tests run from the app module folder.
    private fun names(path: String): Set<String> =
        nameRegex.findAll(File(path).readText()).map { it.groupValues[1] }.toSet()

    @Test
    fun khmerHasEveryEnglishString() {
        val english = names("src/main/res/values/strings.xml")
        val khmer = names("src/main/res/values-km/strings.xml")
        assertEquals("Missing in values-km/strings.xml", emptySet<String>(), english - khmer)
        assertEquals("Only in values-km/strings.xml", emptySet<String>(), khmer - english)
    }
}
