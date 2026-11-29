package com.eangly.khmer_calture.data.repository

import com.eangly.khmer_calture.data.model.CulturalItem
import java.text.Normalizer

/**
 * Search that forgives spelling. Khmer words have many English spellings (Pchum / Phchum Ben,
 * Bon Om Touk / Tuk, krama / kroma), so Latin queries are compared by a loose "sound key"
 * (no spaces, accents, doubled letters or the h in ph/th/kh/ch/sh), and against a list of other
 * spellings and names for each item. Khmer-script queries are matched as written.
 */
object SearchMatcher {

    /** Other spellings and common names people search for, by item id. */
    val aliases: Map<String, List<String>> = mapOf(
        "angkor_wat" to listOf("angkor vat", "nokor wat"),
        "bayon_temple" to listOf("prasat bayon", "smiling faces"),
        "banteay_srei" to listOf("banteay srey", "bantey srei", "citadel of women"),
        "preah_vihear" to listOf("prasat preah vihear", "phra wihan"),
        "sambor_prei_kuk" to listOf("sambo prei kuk", "isanapura", "ishanapura"),
        "apsara_dance" to listOf("apsara", "robam apsara", "royal ballet", "classical dance"),
        "lakhon_khol" to listOf("lakhaon khol", "lkhon khol", "masked dance"),
        "robam_trot" to listOf("trot dance"),
        "pailin_peacock_dance" to listOf("peacock dance", "kngaok", "kngok"),
        "sbek_thom" to listOf("sbaek thom", "nang sbek", "shadow puppet"),
        "khmer_silk_weaving" to listOf("hol", "ikat", "pidan", "pidau", "silk"),
        "khmer_silverware" to listOf("silversmith", "betel box"),
        "terracotta_pottery" to listOf("kompong chhnang", "pottery", "clay pot"),
        "sampot_chang_kben" to listOf("chang kben", "sompot"),
        "khmer_krama" to listOf("kroma", "kramar", "scarf"),
        "sampot_hol" to listOf("sompot hol"),
        "royal_ceremonial_attire" to listOf("sbai", "royal dress"),
        "khmer_new_year" to listOf("chol chnam thmey", "chaul chnam thmei", "choul chnam thmei", "new year", "songkran", "sangkran"),
        "pchum_ben" to listOf("prachum ben", "ancestors day", "bay ben"),
        "water_festival" to listOf("bon om tuk", "bon om touk", "om touk", "boat race"),
        "royal_ploughing_ceremony" to listOf("plowing", "chrat preah nongkol", "oxen"),
        "fish_amok" to listOf("amok trey", "amoc", "steamed fish curry"),
        "samlor_korko" to listOf("samlar korko", "kako", "korkor"),
        "nom_banh_chok" to listOf("num banh chok", "khmer noodles"),
        "beef_lok_lak" to listOf("loklak", "lukluk"),
        "kralan" to listOf("krolan", "bamboo sticky rice"),
        "roneat_ek" to listOf("ronat", "xylophone"),
        "chapei_dang_veng" to listOf("chapey", "lute"),
        "tro_khmer" to listOf("fiddle"),
        "kraapeu" to listOf("krapeu", "takhe", "crocodile zither"),
        "chhing" to listOf("ching", "cymbals"),
        "skor_thom" to listOf("skor", "drum"),
        "koh_ker" to listOf("kohker", "lingapura", "prasat thom"),
        "ta_prohm" to listOf("taprohm", "tomb raider"),
        "kun_lbokator" to listOf("bokator", "labokator"),
        "kun_khmer" to listOf("pradal serey", "khmer boxing", "kickboxing"),
        "teanh_prot" to listOf("tug of war", "teanh prat"),
        "khmer_script" to listOf("alphabet", "aksar khmer", "writing"),
        "reamker" to listOf("ramayana", "ream ker", "hanuman"),
        "sampeah" to listOf("sompeah", "greeting", "wai"),
        "khmer_wedding" to listOf("wedding", "marriage", "apea pipea"),
        "neak_ta" to listOf("neakta", "spirit house", "spirits"),
        "monks_pagoda" to listOf("monk", "pagoda", "wat", "buddhism", "alms"),
    )

    fun matches(item: CulturalItem, query: String): Boolean {
        val q = query.trim()
        if (q.isEmpty()) return true
        if (exactMatch(item, q)) return true
        if (q.any { it in 'ក'..'៿' }) return false // Khmer script: matched as written only
        val key = soundKey(q)
        if (key.length < 2) return false
        val haystack = buildList {
            add(item.title)
            addAll(item.tags)
            addAll(aliases[item.id].orEmpty())
            item.location?.let { add(it.name); add(it.province) }
        }
        return haystack.any { key in soundKey(it) }
    }

    /** Plain matching on the visible texts in both languages (what search did before). */
    private fun exactMatch(item: CulturalItem, q: String): Boolean =
        item.title.contains(q, ignoreCase = true) ||
            item.khmerTitle.contains(q, ignoreCase = true) ||
            item.shortDescription.contains(q, ignoreCase = true) ||
            item.description.contains(q, ignoreCase = true) ||
            item.significance.contains(q, ignoreCase = true) ||
            item.khmer?.shortDescription?.contains(q) == true ||
            item.khmer?.description?.contains(q) == true ||
            item.historicalEra.contains(q, ignoreCase = true) ||
            item.tags.any { it.contains(q, ignoreCase = true) } ||
            (item.location != null && (
                item.location.name.contains(q, ignoreCase = true) ||
                    item.location.province.contains(q, ignoreCase = true)
                ))

    /**
     * A loose spelling key: lowercase, no accents or punctuation, "h" dropped after p/t/k/c/s,
     * "ou" read as "u", doubled letters collapsed. "Phchum Ben" and "pchum-ben" both give "pcumben".
     */
    fun soundKey(text: String): String {
        val plain = Normalizer.normalize(text.lowercase(), Normalizer.Form.NFD)
            .replace(Regex("\\p{Mn}+"), "")
            .replace(Regex("[^a-z0-9]"), "")
        return plain
            .replace(Regex("([ptkcs])h"), "$1")
            .replace("ou", "u")
            .replace(Regex("(.)\\1+"), "$1")
    }
}
