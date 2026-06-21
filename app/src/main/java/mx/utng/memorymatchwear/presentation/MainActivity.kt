package mx.utng.memorymatchwear.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.wear.compose.material3.MaterialTheme
import mx.utng.memorymatchwear.presentation.presentation.MemoryViewModelFactory
import mx.utng.memorymatchwear.presentation.presentation.board.BoardScreen
import mx.utng.memorymatchwear.presentation.presentation.board.MemoryViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val model: MemoryViewModel = viewModel(
                    factory = MemoryViewModelFactory(applicationContext)
                )
                BoardScreen(viewModel = model)
            }
        }
    }
}
