package mx.utng.memorymatchwear.presentation.data.repository

import mx.utng.memorymatchwear.presentation.data.datasource.BestTimeDataSource
import mx.utng.memorymatchwear.presentation.domain.usecase.repository.BestTimeRepository

class BestTimeRepositoryImpl(
    private val dataSource: BestTimeDataSource
) : BestTimeRepository {
    override suspend fun getBestTime(): Long = dataSource.getBestTime()
    override suspend fun saveBestTime(seconds: Long) = dataSource.saveBestTime(seconds)
}
