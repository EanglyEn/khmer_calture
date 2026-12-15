package com.eangly.khmer_calture.data.remote

import com.eangly.khmer_calture.data.model.CategoryDetails
import com.eangly.khmer_calture.data.model.CulturalItem
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.decodeFromJsonElement
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject

/**
 * Reads the API's item JSON (the same shape as the Flutter app's items.json) into [CulturalItem]s.
 *
 * There a detail section's `type` is a short name such as "Architecture"; kotlinx.serialization
 * expects the class's full name, so it is rewritten before decoding.
 */
object ItemsJson {

    /** The JSON keys this reader changes before decoding. */
    private enum class Key(val json: String) {
        DETAILS("details"),
        KHMER("khmer"),
        TYPE("type"),
    }

    private val json = Json { ignoreUnknownKeys = true }

    private val detailsPrefix = CategoryDetails::class.qualifiedName + "."

    fun parse(text: String): List<CulturalItem> =
        json.parseToJsonElement(text).jsonArray.map { element ->
            json.decodeFromJsonElement<CulturalItem>(withFullDetailTypes(element.jsonObject))
        }

    /** [obj] with its `details` section's type rewritten, if it has one. */
    private fun withFullDetailType(obj: JsonObject): JsonObject {
        val details = obj[Key.DETAILS.json] ?: return obj
        return JsonObject(obj + (Key.DETAILS.json to fullType(details)))
    }

    /** The item's own details and its Khmer details, both rewritten. */
    private fun withFullDetailTypes(item: JsonObject): JsonObject {
        val withDetails = withFullDetailType(item)
        val khmer = item[Key.KHMER.json] as? JsonObject ?: return withDetails
        return JsonObject(withDetails + (Key.KHMER.json to withFullDetailType(khmer)))
    }

    private fun fullType(details: JsonElement): JsonElement {
        val obj = details as? JsonObject ?: return details
        val type = (obj[Key.TYPE.json] as? JsonPrimitive)?.takeIf { it.isString }?.content ?: return details
        if (type.contains('.')) return details
        return JsonObject(obj + (Key.TYPE.json to JsonPrimitive(detailsPrefix + type)))
    }
}
