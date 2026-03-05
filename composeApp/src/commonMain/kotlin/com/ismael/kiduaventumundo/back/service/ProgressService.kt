package com.ismael.kiduaventumundo.back.service

import com.ismael.kiduaventumundo.back.model.ProgressUpdate
import com.ismael.kiduaventumundo.back.model.StarProgress
import com.ismael.kiduaventumundo.back.repository.ProgressRepository

class ProgressService : ProgressRepository {
    private val progressByUserId = mutableMapOf<String, StarProgress>()

    override fun getProgress(userId: String): StarProgress {
        return progressByUserId.getOrPut(userId) { StarProgress() }
    }

    override fun updateProgress(userId: String, update: ProgressUpdate): StarProgress {
        val current = getProgress(userId)
        val updated = StarProgress(
            stars = (current.stars + update.starsToAdd).coerceAtLeast(0),
            completedLevels = (current.completedLevels + update.completedLevelsToAdd).coerceAtLeast(0),
        )
        progressByUserId[userId] = updated
        return updated
    }

    override fun resetProgress(userId: String) {
        progressByUserId[userId] = StarProgress()
    }
}
