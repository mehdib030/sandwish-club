package com.u.sandwichclub.model

data class Sandwich @JvmOverloads constructor(
    var mainName: String = "",
    var alsoKnownAs: List<String> = emptyList(),
    var placeOfOrigin: String = "",
    var description: String = "",
    var image: String = "",
    var ingredients: List<String> = emptyList()
)
