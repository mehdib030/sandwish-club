package com.u.sandwichclub.utils

import com.u.sandwichclub.model.Sandwich
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject

object JsonUtils {

    @JvmStatic
    fun parseSandwichJson(json: String): Sandwich {
        val sandwich = Sandwich()
        try {
            val sandwichJson = JSONObject(json)
            val name = sandwichJson.getJSONObject("name")
            sandwich.mainName = name.getString("mainName")
            sandwich.alsoKnownAs = convertJSONArrayToList(name.getJSONArray("alsoKnownAs"))
            sandwich.description = sandwichJson.getString("description")
            sandwich.image = sandwichJson.getString("image")
            sandwich.ingredients = convertJSONArrayToList(sandwichJson.getJSONArray("ingredients"))
            sandwich.placeOfOrigin = sandwichJson.getString("placeOfOrigin")
        } catch (e: JSONException) {
            e.printStackTrace()
        }
        return sandwich
    }

    private fun convertJSONArrayToList(jsonArray: JSONArray): List<String> {
        val list = mutableListOf<String>()
        for (i in 0 until jsonArray.length()) {
            try {
                list.add(jsonArray.getString(i))
            } catch (e: JSONException) {
                e.printStackTrace()
            }
        }
        return list
    }
}
