package com.idiom.cathcer.data.model

data class IdiomSet(
    val id: String,
    val name: String,
    val coverImage: String,
    val idioms: List<Idiom>,
    val isComingSoon: Boolean = false,
    val learningStatus: LearningStatus = LearningStatus.NOT_STARTED,
) {
    fun randomTen(): List<Idiom> = idioms.shuffled().take(10)
}

