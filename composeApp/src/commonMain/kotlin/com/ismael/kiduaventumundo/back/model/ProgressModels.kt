package com.ismael.kiduaventumundo.back.model

data class StarProgress(
    val stars: Int = 0,
    val completedLevels: Int = 0,
)

data class ProgressUpdate(
    val starsToAdd: Int = 0,
    val completedLevelsToAdd: Int = 0,
)
