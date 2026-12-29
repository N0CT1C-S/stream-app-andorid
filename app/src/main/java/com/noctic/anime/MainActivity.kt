package com.noctic.anime

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.ShowChart
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.noctic.anime.ui.screens.home.AnimeCardItem
import com.noctic.anime.ui.screens.home.HomeScreen
import com.noctic.anime.ui.screens.login.LoginScreen
import com.noctic.anime.ui.screens.player.PlayerScreen
import com.noctic.anime.ui.screens.progress.ProgressScreen
import com.noctic.anime.ui.theme.AnimeTheme
import com.noctic.anime.ui.theme.MutedText
import com.noctic.anime.ui.theme.PureBlack
import com.noctic.anime.ui.theme.PureWhite
import com.noctic.anime.ui.theme.SurfaceDark

private enum class AppScreen { LOGIN, HOME, PROGRESS, PLAYER }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val sampleItems = listOf(
            AnimeCardItem("1", "Frieren", "EP 28", "SELESAI"),
            AnimeCardItem("2", "Solo Leveling", "EP 12", "ONGOING"),
            AnimeCardItem("3", "Dandadan", "EP 12", "SELESAI"),
            AnimeCardItem("4", "Blue Box", "EP 10", "ONGOING")
        )

        val sampleActivity = listOf(
            0, 1, 2, 0, 1, 3, 2,
            1, 0, 2, 2, 3, 1, 0,
            2, 1, 3, 2, 1, 0, 2,
            3, 2, 1, 2, 3, 2, 1
        )

        setContent {
            AnimeTheme {
                var screen by remember { mutableStateOf(AppScreen.LOGIN) }
                var activeStreamUrl by remember { mutableStateOf("") }

                val showBottomBar = screen == AppScreen.HOME || screen == AppScreen.PROGRESS

                Scaffold(
                    containerColor = PureBlack,
                    bottomBar = {
                        if (showBottomBar) {
                            NavigationBar(containerColor = SurfaceDark) {
                                NavigationBarItem(
                                    selected = screen == AppScreen.HOME,
                                    onClick = { screen = AppScreen.HOME },
                                    icon = { Icon(Icons.Outlined.Home, contentDescription = "Home") },
                                    label = { Text("HOME") },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = PureWhite,
                                        selectedTextColor = PureWhite,
                                        unselectedIconColor = MutedText,
                                        unselectedTextColor = MutedText,
                                        indicatorColor = PureBlack
                                    )
                                )
                                NavigationBarItem(
                                    selected = screen == AppScreen.PROGRESS,
                                    onClick = { screen = AppScreen.PROGRESS },
                                    icon = { Icon(Icons.Outlined.ShowChart, contentDescription = "Progress") },
                                    label = { Text("PROGRESS") },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = PureWhite,
                                        selectedTextColor = PureWhite,
                                        unselectedIconColor = MutedText,
                                        unselectedTextColor = MutedText,
                                        indicatorColor = PureBlack
                                    )
                                )
                            }
                        }
                    }
                ) { padding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(PureBlack)
                            .padding(padding)
                    ) {
                        when (screen) {
                            AppScreen.LOGIN -> LoginScreen(
                                logoResId = R.drawable.logo,
                                onLoginSuccess = { screen = AppScreen.HOME },
                                onContinueGuest = { screen = AppScreen.HOME }
                            )

                            AppScreen.HOME -> HomeScreen(
                                logoResId = R.drawable.logo,
                                streakDays = 7,
                                level = 12,
                                continueTitle = "Solo Leveling",
                                continueEpisode = "EP 08 / 12",
                                continueProgress = 0.65f,
                                items = sampleItems,
                                onContinueClick = {
                                    activeStreamUrl = "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8"
                                    screen = AppScreen.PLAYER
                                },
                                onAnimeClick = {
                                    activeStreamUrl = "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8"
                                    screen = AppScreen.PLAYER
                                }
                            )

                            AppScreen.PROGRESS -> ProgressScreen(
                                level = 12,
                                rankName = "REGULAR",
                                currentXp = 1240,
                                nextLevelXp = 1500,
                                streakDays = 7,
                                todayWatched = 1,
                                dailyTarget = 2,
                                activityLevels = sampleActivity
                            )

                            AppScreen.PLAYER -> PlayerScreen(
                                streamUrl = activeStreamUrl,
                                onBack = { screen = AppScreen.HOME }
                            )
                        }
                    }
                }
            }
        }
    }
}
