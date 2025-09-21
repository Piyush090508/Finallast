// HomeViewModel.kt
package com.bramhcode.worldwise.ui.home // <-- FIXED PACKAGE NAME

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.update

// Simple data models
data class Stat(val title: String, val value: String, val subtitle: String)
data class TaskItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val progressPercent: Int,
    val reward: String
)
data class LeaderboardEntry(val rank: Int, val name: String, val points: Int)

data class HomeUiState(
    val welcomeName: String = "Alex",
    val streakDays: Int = 7,
    val rank: Int = 12,
    val coins: Int = 420,
    val stats: List<Stat> = emptyList(),
    val tasks: List<TaskItem> = emptyList(),
    val leaderboard: List<LeaderboardEntry> = emptyList(),
    val isLoading: Boolean = false
)

class HomeViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState(isLoading = true))
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            delay(250) // simulate small delay
            _uiState.update {
                it.copy(
                    welcomeName = "Asha",
                    streakDays = 7,
                    rank = 12,
                    coins = 1240,
                    stats = sampleStats(),
                    tasks = sampleTasks(),
                    leaderboard = sampleLeaderboard(),
                    isLoading = false
                )
            }
        }
    }

    // Public actions that UI can call:
    fun startQuiz() {
        viewModelScope.launch {
            _uiState.update { it.copy(coins = it.coins + 10) }
        }
    }

    fun startDailyChallenge() {
        viewModelScope.launch {
            val updatedTasks = _uiState.value.tasks.mapIndexed { idx, t ->
                if (idx == 0) t.copy(progressPercent = minOf(100, t.progressPercent + 20))
                else t
            }
            _uiState.update { it.copy(tasks = updatedTasks) }
        }
    }

    fun startWeeklyTask() {
        viewModelScope.launch {
            val updatedTasks = _uiState.value.tasks.map { t ->
                if (t.title.contains("Weekly")) t.copy(progressPercent = minOf(100, t.progressPercent + 30))
                else t
            }
            _uiState.update { it.copy(tasks = updatedTasks) }
        }
    }

    fun openLeaderboard() {
        viewModelScope.launch {
            val rotated = _uiState.value.leaderboard.shuffled()
            _uiState.update { it.copy(leaderboard = rotated) }
        }
    }

    // Helper sample data providers (replace with repository/network calls in a real app)
    private fun sampleStats() = listOf(
        Stat("Rank", "12", "Global"),
        Stat("Streak", "7", "days"),
        Stat("GreenPoints", "1,240", "earned")
    )

    private fun sampleTasks() = listOf(
        TaskItem("t1", "Daily Quiz", "Quick eco quiz (5 Qs)", 40, "+100 GreenPoints"),
        TaskItem("t2", "Daily Challenge", "Pick up 2 plastic items", 20, "+50 GreenPoints"),
        TaskItem("t3", "Weekly Task", "Plant a sapling", 0, "+500 GreenPoints")
    )

    private fun sampleLeaderboard() = listOf(
        LeaderboardEntry(1, "Maya", 4120),
        LeaderboardEntry(2, "Ravi", 3980),
        LeaderboardEntry(3, "Sam", 3740),
        LeaderboardEntry(4, "You", 1240),
        LeaderboardEntry(5, "Isha", 820)
    )
}