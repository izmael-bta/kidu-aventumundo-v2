package com.ismael.kiduaventumundo.back.repository

import com.ismael.kiduaventumundo.back.model.ProgressUpdate
import com.ismael.kiduaventumundo.back.model.StarProgress

interface ProgressRepository {
    fun getProgress(userId: String): StarProgress
    fun updateProgress(userId: String, update: ProgressUpdate): StarProgress
    fun resetProgress(userId: String)
}
