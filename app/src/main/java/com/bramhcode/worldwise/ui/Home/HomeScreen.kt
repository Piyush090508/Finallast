// HomeScreen.kt
package com.bramhcode.worldwise.ui.home // <-- FIXED PACKAGE NAME

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier, // Added modifier for consistency
    viewModel: HomeViewModel = viewModel(),
    onNavigateToQuiz: () -> Unit = {},
    onNavigateToLeaderboard: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()

    val darkBg = Color(0xFF0B0F12)
    val cyan = Color(0xFF00E5A8)
    val green = Color(0xFF22C55E)

    Scaffold(
        modifier = modifier, // Applied modifier
        topBar = {
            TopAppBar(
                title = {
                    Text("World Wise", fontWeight = FontWeight.Bold)
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = darkBg),
                actions = {
                    IconButton(onClick = {}) {
                        Icon(
                            imageVector = Icons.Filled.Notifications,
                            contentDescription = "Notifications"
                        )
                    }
                }
            )
        },
        containerColor = darkBg
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                GreetingHeader(uiState.welcomeName, uiState.coins)

                Spacer(modifier = Modifier.height(12.dp))

                QuickStatsRow(uiState.stats, green, cyan)

                Spacer(modifier = Modifier.height(16.dp))

                ActionButtonsRow(
                    onStartQuiz = {
                        viewModel.startQuiz()
                        onNavigateToQuiz()
                    },
                    onDailyChallenge = { viewModel.startDailyChallenge() },
                    onWeeklyTask = { viewModel.startWeeklyTask() },
                    onLeaderboard = {
                        viewModel.openLeaderboard()
                        onNavigateToLeaderboard()
                    },
                    accent = cyan
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text("Tasks", style = MaterialTheme.typography.titleMedium, color = Color.White)
                Spacer(modifier = Modifier.height(8.dp))
                TaskList(uiState.tasks)

                Spacer(modifier = Modifier.height(16.dp))

                Text("Leaderboard", style = MaterialTheme.typography.titleMedium, color = Color.White)
                Spacer(modifier = Modifier.height(8.dp))
                Leaderboard(uiState.leaderboard)
            }
        }
    }
}

@Composable
private fun GreetingHeader(name: String, currentCoins: Int) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(110.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF071014))
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .background(
                        brush = Brush.linearGradient(listOf(Color(0xFF00E5A8), Color(0xFF00B3FF))),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Outlined.Eco, contentDescription = "eco", tint = Color.White)
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text("Welcome back,", color = Color.Gray)
                Text(name, color = Color.White, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            }

            Column(horizontalAlignment = Alignment.End) {
                Text("GreenPoints", color = Color.Gray)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Star, contentDescription = "coins", tint = Color.Yellow)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("$currentCoins", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun QuickStatsRow(stats: List<Stat>, green: Color, cyan: Color) {
    if (stats.isEmpty()) return

    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        items(stats) { s ->
            Card(
                modifier = Modifier.size(width = 140.dp, height = 92.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF091018))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(s.value, color = Color.White, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(s.title, color = Color.Gray, style = MaterialTheme.typography.bodySmall)
                    Text(s.subtitle, color = Color.LightGray, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
private fun ActionButtonsRow(
    onStartQuiz: () -> Unit,
    onDailyChallenge: () -> Unit,
    onWeeklyTask: () -> Unit,
    onLeaderboard: () -> Unit,
    accent: Color
) {
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
        FilledTonalButton(onClick = onStartQuiz, modifier = Modifier.weight(1f)) {
            Icon(Icons.Outlined.HelpOutline, contentDescription = "quiz")
            Spacer(Modifier.width(8.dp))
            Text("Start Quiz")
        }
        FilledTonalButton(onClick = onDailyChallenge, modifier = Modifier.weight(1f)) {
            Icon(Icons.Outlined.FlashOn, contentDescription = "daily")
            Spacer(Modifier.width(8.dp))
            Text("Daily Challenge")
        }
        IconButton(onClick = onLeaderboard, modifier = Modifier.size(48.dp)) {
            Icon(Icons.Outlined.Leaderboard, contentDescription = "leaderboard", tint = accent)
        }
    }
}

@Composable
private fun TaskList(tasks: List<TaskItem>) {
    if (tasks.isEmpty()) return

    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.heightIn(max = 220.dp)) {
        items(tasks) { t ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(72.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF07121A))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(t.title, color = Color.White, fontWeight = FontWeight.SemiBold)
                        Text(t.subtitle, color = Color.Gray, style = MaterialTheme.typography.bodySmall)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(t.reward, color = Color(0xFF00E5A8), fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(6.dp))
                        LinearProgressIndicator(
                            progress = t.progressPercent / 100f,
                            modifier = Modifier
                                .width(120.dp)
                                .height(6.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun Leaderboard(entries: List<LeaderboardEntry>) {
    if (entries.isEmpty()) return

    Card(shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFF07121A))) {
        Column(Modifier.fillMaxWidth().padding(12.dp)) {
            for (e in entries) {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CircleAvatarWithRank(rank = e.rank)
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(e.name, color = Color.White, fontWeight = FontWeight.SemiBold)
                        Text("${e.points} pts", color = Color.Gray, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

@Composable
private fun CircleAvatarWithRank(rank: Int, icon: ImageVector = Icons.Filled.Person) {
    Box(
        modifier = Modifier
            .size(40.dp)
            .background(
                brush = Brush.linearGradient(listOf(Color(0xFF00E5A8), Color(0xFF00B3FF))),
                shape = CircleShape
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(rank.toString(), color = Color.White, fontWeight = FontWeight.Bold)
    }
}