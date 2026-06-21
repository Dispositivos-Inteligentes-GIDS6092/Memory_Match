package mx.utng.memorymatchwear.presentation.domain.usecase

import mx.utng.memorymatchwear.presentation.domain.usecase.repository.BestTimeRepository

class SaveBestTimeUseCase(
    private val repository: BestTimeRepository
) {
    suspend operator fun invoke(seconds: Long) {
        repository.saveBestTime(seconds)
    }
}