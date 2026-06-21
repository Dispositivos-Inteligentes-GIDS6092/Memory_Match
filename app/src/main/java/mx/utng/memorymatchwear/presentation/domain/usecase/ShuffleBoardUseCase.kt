package mx.utng.memorymatchwear.presentation.domain.usecase

import mx.utng.memorymatchwear.presentation.domain.model.Card
import mx.utng.memorymatchwear.presentation.domain.model.CardSymbol

class ShuffleBoardUseCase {
    operator fun invoke(): List<Card> =
        CardSymbol.values()
            .flatMap { symbol -> listOf(symbol, symbol) }
            .shuffled()
            .mapIndexed { index, symbol ->
                Card(id = index, symbol = symbol)
            }
}