package com.idiom.cathcer.data.model

enum class LearningStatus {
    NOT_STARTED,
    LEARNING,
    COMPLETED;

    val isCompleted: Boolean
        get() = this == COMPLETED

    val statusForComingSoon: String
        get() = "Updated every month"
}

