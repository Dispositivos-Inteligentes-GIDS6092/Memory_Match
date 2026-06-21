package mx.utng.memorymatchwear.presentation.presentation.board

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.foundation.lazy.items
import androidx.wear.compose.foundation.lazy.rememberScalingLazyListState
import androidx.wear.compose.material.PositionIndicator
import androidx.wear.compose.material3.AppScaffold
import androidx.wear.compose.material3.ListHeader
import androidx.wear.compose.material3.ScreenScaffold
import androidx.wear.compose.material3.Text
import androidx.wear.compose.material3.TimeText
import mx.utng.memorymatchwear.presentation.domain.model.GamePhase
import mx.utng.memorymatchwear.presentation.domain.model.GameState

@Composable
fun BoardScreen(viewModel: MemoryViewModel = viewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val haptic = LocalHapticFeedback.current

    LaunchedEffect(Unit) {
        viewModel.effects.collect { effect ->
            when (effect) {
                GameEffect.HapticMatch -> {
                    haptic.performHapticFeedback(
                        androidx.compose.ui.hapticfeedback.HapticFeedbackType.LongPress
                    )
                }
                GameEffect.HapticMiss -> {
                    haptic.performHapticFeedback(
                        androidx.compose.ui.hapticfeedback.HapticFeedbackType.LongPress
                    )
                }
                GameEffect.HapticVictory -> {
                    repeat(3) {
                        haptic.performHapticFeedback(
                            androidx.compose.ui.hapticfeedback.HapticFeedbackType.LongPress
                        )
                        kotlinx.coroutines.delay(150L)
                    }
                }
            }
        }
    }

    if (state.phase == GamePhase.WON) {
        VictoryScreen(
            state = state,
            onRestart = viewModel::startNewGame
        )
        return
    }

    AppScaffold {
        val listState = rememberScalingLazyListState()

        ScreenScaffold(
            scrollState = listState,
            timeText = { TimeText() }
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFF0A0A1E))
            ) {
                ScalingLazyColumn(
                    modifier = Modifier
                        .fillMaxSize(),
                    state = listState,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    item {
                        ListHeader {
                            Text(
                                text = "⏱ ${state.elapsedSeconds}s · 🎯 ${state.moves} mov",
                                modifier = Modifier.fillMaxWidth(),
                                textAlign = TextAlign.Center,
                                style = androidx.wear.compose.material3.MaterialTheme.typography.labelSmall
                            )
                        }
                    }

                    items(state.board.chunked(3)) { row ->
                        Row(
                            modifier = Modifier.padding(vertical = 3.dp),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            row.forEach { card ->
                                val index = state.board.indexOf(card)
                                CardItem(
                                    card = card,
                                    onTap = { viewModel.onCardTapped(index) },
                                    modifier = Modifier.size(52.dp)
                                )
                            }
                            repeat(3 - row.size) {
                                Box(modifier = Modifier.size(52.dp))
                            }
                        }
                    }
                }

                PositionIndicator(
                    scalingLazyListState = listState
                )
            }
        }
    }
}
