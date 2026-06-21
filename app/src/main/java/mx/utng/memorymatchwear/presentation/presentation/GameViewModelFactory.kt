package mx.utng.memorymatchwear.presentation.presentation


import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import mx.utng.memorymatchwear.presentation.data.datasource.BestTimeDataSource
import mx.utng.memorymatchwear.presentation.data.repository.BestTimeRepositoryImpl
import mx.utng.memorymatchwear.presentation.domain.usecase.CheckMatchUseCase
import mx.utng.memorymatchwear.presentation.domain.usecase.FlipCardUseCase
import mx.utng.memorymatchwear.presentation.domain.usecase.GetBestTimeUseCase
import mx.utng.memorymatchwear.presentation.domain.usecase.SaveBestTimeUseCase
import mx.utng.memorymatchwear.presentation.domain.usecase.ShuffleBoardUseCase
import mx.utng.memorymatchwear.presentation.domain.usecase.repository.BestTimeRepository
import mx.utng.memorymatchwear.presentation.presentation.board.MemoryViewModel

class MemoryViewModelFactory(private val context: Context) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val dataSource = BestTimeDataSource(context)
        val repository: BestTimeRepository = BestTimeRepositoryImpl(dataSource)

        return MemoryViewModel(
            shuffleBoard = ShuffleBoardUseCase(),
            flipCard = FlipCardUseCase(),
            checkMatch = CheckMatchUseCase(),
            saveBestTime = SaveBestTimeUseCase(repository),
            getBestTime = GetBestTimeUseCase(repository),
        ) as T
    }
}
