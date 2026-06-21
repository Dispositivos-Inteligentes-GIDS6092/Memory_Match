package mx.utng.memorymatchwear.presentation.domain.usecase


import mx.utng.memorymatchwear.presentation.domain.usecase.repository.BestTimeRepository

class GetBestTimeUseCase(
    private val repository: BestTimeRepository
) {
    suspend operator fun invoke(): Long = repository.getBestTime()
}