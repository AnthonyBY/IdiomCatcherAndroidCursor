package com.idiom.cathcer.data.model

data class Idiom(
    val id: String,
    val imageName: String,
    val title: String,
    val meaning: String,
    val origin: String = "",
    val examples: String = "",
) {
    val translation: String
        get() = listOf(title, meaning, origin, examples)
            .filter { it.isNotEmpty() }
            .joinToString("\n")
}

