// ProfileViewModel.kt
package com.bramhcode.worldwise.ui.profile

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Eco
import androidx.compose.material.icons.outlined.EnergySavingsLeaf
import androidx.compose.material.icons.outlined.Recycling
import androidx.compose.material.icons.outlined.WorkspacePremium
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// Data model for a user's achievement badge
data class Badge(
    val name: String,
    val icon: ImageVector,
    val color: Color
)

// UI State for the Profile Screen
data class ProfileUiState(
    val name: String = "",
    val username: String = "",
    val bio: String = "",
    val profilePicUrl: String = "",
    val rank: Int = 0,
    val stars: Int = 0,
    val badges: List<Badge> = emptyList(),
    val isLoading: Boolean = true
)

class ProfileViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    init {
        // Simulate loading profile data from a repository or network
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            delay(400) // Simulate network delay
            _uiState.update {
                it.copy(
                    name = "Asha Reddy",
                    username = "@asha_eco",
                    bio = "Passionate about sustainable living and making a positive impact on our planet. Let's make the world wiser, together! 🌍✨",
                    // Using a placeholder image URL
                    profilePicUrl = "https://images.unsplash.com/photo-1438761681033-6461ffad8d80?w=500&q=80",
                    rank = 12,
                    stars = 1240,
                    badges = sampleBadges(),
                    isLoading = false
                )
            }
        }
    }

    private fun sampleBadges(): List<Badge> {
        return listOf(
            Badge("Eco-Beginner", Icons.Outlined.Eco, Color(0xFF22C55E)),
            Badge("Recycle Rookie", Icons.Outlined.Recycling, Color(0xFF3B82F6)),
            Badge("Energy Saver", Icons.Outlined.EnergySavingsLeaf, Color(0xFFF59E0B)),
            Badge("Quiz Master", Icons.Outlined.WorkspacePremium, Color(0xFF8B5CF6))
        )
    }
}