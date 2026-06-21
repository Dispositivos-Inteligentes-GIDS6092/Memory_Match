package mx.utng.memorymatchwear.presentation

import mx.utng.memorymatchwear.presentation.domain.model.CardSymbol
import mx.utng.memorymatchwear.presentation.domain.model.GamePhase
import mx.utng.memorymatchwear.presentation.domain.model.GameState
import mx.utng.memorymatchwear.presentation.domain.usecase.CheckMatchUseCase
import mx.utng.memorymatchwear.presentation.domain.usecase.FlipCardUseCase
import mx.utng.memorymatchwear.presentation.domain.usecase.MatchResult
import mx.utng.memorymatchwear.presentation.domain.usecase.ShuffleBoardUseCase
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MemoryMatchTest {

    private val shuffle = ShuffleBoardUseCase()
    private val flip = FlipCardUseCase()
    private val check = CheckMatchUseCase()

    @Test
    fun boardHas12Cards() {
        assertEquals(12, shuffle().size)
    }

    @Test
    fun boardHasExactly2OfEachSymbol() {
        val board = shuffle()
        CardSymbol.entries.forEach { symbol ->
            assertEquals(2, board.count { it.symbol == symbol })
        }
    }

    @Test
    fun flipSetsCardIsFlippedToTrue() {
        val board = shuffle()
        val state = GameState(
            board = board,
            phase = GamePhase.SELECTING_FIRST
        )
        val next = flip(state, 0)

        assertTrue(next.board[0].isFlipped)
        assertEquals(0L, next.firstSelected?.toLong())
        assertEquals(GamePhase.WAITING_SECOND, next.phase)
    }

    @Test
    fun flipIgnoresAlreadyFlippedCard() {
        val board = shuffle()
        val state = GameState(
            board = board,
            phase = GamePhase.SELECTING_FIRST
        )
        val afterFirstFlip = flip(state, 0)
        val afterSecondFlip = flip(afterFirstFlip, 0)

        assertEquals(afterFirstFlip, afterSecondFlip)
    }

    @Test
    fun checkMatchReturnsHitWhenSymbolsMatch() {
        val board = shuffle().toMutableList()
        board[0] = board[0].copy(
            symbol = CardSymbol.COMPOSE,
            isFlipped = true
        )
        board[1] = board[1].copy(
            symbol = CardSymbol.COMPOSE,
            isFlipped = true
        )

        val state = GameState(
            board = board,
            firstSelected = 0,
            secondSelected = 1
        )

        assertEquals(MatchResult.HIT, check(state))
    }

    @Test
    fun checkMatchReturnsMissWhenSymbolsDiffer() {
        val board = shuffle().toMutableList()
        board[0] = board[0].copy(
            symbol = CardSymbol.COMPOSE,
            isFlipped = true
        )
        board[1] = board[1].copy(
            symbol = CardSymbol.ROOM,
            isFlipped = true
        )

        val state = GameState(
            board = board,
            firstSelected = 0,
            secondSelected = 1
        )

        assertEquals(MatchResult.MISS, check(state))
    }

    @Test
    fun checkMatchReturnsPendingWhenNotEnoughCardsSelected() {
        val board = shuffle()
        val state = GameState(
            board = board,
            firstSelected = 0,
            secondSelected = null
        )

        assertEquals(MatchResult.PENDING, check(state))
    }
}
