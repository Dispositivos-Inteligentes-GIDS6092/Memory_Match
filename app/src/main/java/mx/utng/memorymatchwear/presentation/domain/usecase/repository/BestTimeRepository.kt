package mx.utng.memorymatchwear.presentation.domain.usecase.repository

interface BestTimeRepository {
    suspend fun getBestTime(): Long
    suspend fun saveBestTime(seconds: Long)
}