package com.noctic.anime

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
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
import com.noctic.anime.ui.screens.history.HistoryItem
import com.noctic.anime.ui.screens.history.HistoryScreen
import com.noctic.anime.ui.screens.home.AnimeCardItem
import com.noctic.anime.ui.screens.home.HomeScreen
import com.noctic.anime.ui.screens.login.LoginScreen
import com.noctic.anime.ui.screens.player.PlayerScreen
import com.noctic.anime.ui.screens.progress.ProgressScreen
import com.noctic.anime.ui.screens.settings.SettingsScreen
import com.noctic.anime.ui.screens.splash.SplashScreen
import com.noctic.anime.ui.theme.AnimeTheme
import com.noctic.anime.ui.theme.MutedText
import com.noctic.anime.ui.theme.PureBlack
import com.noctic.anime.ui.theme.PureWhite
import com.noctic.anime.ui.theme.SurfaceDark

private enum class AppScreen(val index: Int) {
    SPLASH(-1),
    LOGIN(-1),
    HOME(0),
    HISTORY(1),
    PROGRESS(2),
    SETTINGS(3),
    PLAYER(4)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val sampleItems = listOf(
            AnimeCardItem("1", "Frieren", "EP 28", "SELESAI"),
            AnimeCardItem("2", "Solo Leveling", "EP 12", "ONGOING"),
            AnimeCardItem("3", "Dandadan", "EP 12", "SELESAI"),
            AnimeCardItem("4", "Blue Box", "EP 10", "ONGOING")
        )

        val sampleHistory = listOf(
            HistoryItem("1", "Solo Leveling", "EP 08", "15:20", "23:42", 0.65f),
            HistoryItem("2", "Frieren", "EP 28", "22:18", "24:00", 0.93f),
            HistoryItem("3", "Dandadan", "EP 11", "09:10", "23:30", 0.39f)
        )

        val sampleActivity = listOf(
            0, 1, 2, 0, 1, 3, 2,
            1, 0, 2, 2, 3, 1, 0,
            2, 1, 3, 2, 1, 0, 2,
            3, 2, 1, 2, 3, 2, 1
        )

        setContent {
            AnimeTheme {
                var screen by remember { mutableStateOf(AppScreen.SPLASH) }
                var currentUser by remember { mutableStateOf("USER") }
                var activeStreamUrl by remember { mutableStateOf("") }

                val showBottomBar = screen in listOf(
                    AppScreen.HOME,
                    AppScreen.HISTORY,
                    AppScreen.PROGRESS,
                    AppScreen.SETTINGS
                )

                val navColors = NavigationBarItemDefaults.colors(
                    selectedIconColor = PureWhite,
                    selectedTextColor = PureWhite,
                    unselectedIconColor = MutedText,
                    unselectedTextColor = MutedText,
                    indicatorColor = PureBlack
                )

                Scaffold(
                    containerColor = PureBlack,
                    bottomBar = {
                        AnimatedVisibility(
                            visible = showBottomBar,
                            enter = slideInVertically(
                                initialOffsetY = { it },
                                animationSpec = tween(260, easing = FastOutSlowInEasing)
                            ) + fadeIn(tween(200)),
                            exit = slideOutVertically(
                                targetOffsetY = { it },
                                animationSpec = tween(200, easing = FastOutSlowInEasing)
                            ) + fadeOut(tween(150))
                        ) {
                            NavigationBar(containerColor = SurfaceDark) {
                                NavigationBarItem(
                                    selected = screen == AppScreen.HOME,
                                    onClick = { screen = AppScreen.HOME },
                                    icon = { Icon(Icons.Outlined.Home, contentDescription = "Home") },
                                    label = { Text("HOME") },
                                    colors = navColors
                                )
                                NavigationBarItem(
                                    selected = screen == AppScreen.HISTORY,
                                    onClick = { screen = AppScreen.HISTORY },
                                    icon = { Icon(Icons.Outlined.History, contentDescription = "Riwayat") },
                                    label = { Text("RIWAYAT") },
                                    colors = navColors
                                )
                                NavigationBarItem(
                                    selected = screen == AppScreen.PROGRESS,
                                    onClick = { screen = AppScreen.PROGRESS },
                                    icon = { Icon(Icons.Outlined.ShowChart, contentDescription = "Progress") },
                                    label = { Text("PROGRESS") },
                                    colors = navColors
                                )
                                NavigationBarItem(
                                    selected = screen == AppScreen.SETTINGS,
                                    onClick = { screen = AppScreen.SETTINGS },
                                    icon = { Icon(Icons.Outlined.Settings, contentDescription = "Pengaturan") },
                                    label = { Text("SET") },
                                    colors = navColors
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
                        AnimatedContent(
                            targetState = screen,
                            transitionSpec = {
                                if (targetState == AppScreen.PLAYER || initialState == AppScreen.PLAYER) {
                                    (fadeIn(tween(260)) + slideInVertically { it / 12 }) togetherWith
                                            (fadeOut(tween(200)) + slideOutVertically { it / 12 })
                                } else if (targetState.index >= 0 && initialState.index >= 0) {
                                    val dir = if (targetState.index > initialState.index) 1 else -1
                                    (fadeIn(tween(240, easing = FastOutSlowInEasing)) +
                                            slideInHorizontally(
                                                tween(
                                                    260,
                                                    easing = FastOutSlowInEasing
                                                )
                                            ) { dir * it / 8 }) togetherWith
                                            (fadeOut(tween(180)) +
                                                    slideOutHorizontally(tween(220)) { -dir * it / 12 })
                                } else {
                                    fadeIn(tween(320, easing = FastOutSlowInEasing)) togetherWith
                                            fadeOut(tween(240))
                                }
                            },
                            label = "screen_transition"
                        ) { target ->
                            when (target) {
                                AppScreen.SPLASH -> SplashScreen(
                                    logoResId = R.drawable.logo,
                                    onFinished = { screen = AppScreen.LOGIN }
                                )

                                AppScreen.LOGIN -> LoginScreen(
                                    logoResId = R.drawable.logo,
                                    onLoginSuccess = { name ->
                                        currentUser = name
                                        screen = AppScreen.HOME
                                    },
                                    onContinueGuest = {
                                        currentUser = "GUEST"
                                        screen = AppScreen.HOME
                                    }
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

                                AppScreen.HISTORY -> HistoryScreen(
                                    items = sampleHistory,
                                    onItemClick = {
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

                                AppScreen.SETTINGS -> SettingsScreen(
                                    username = currentUser,
                                    level = 12,
                                    rankName = "REGULAR",
                                    currentXp = 1240,
                                    nextLevelXp = 1500,
                                    onClearCache = { cacheDir.deleteRecursively() },
                                    onLogout = { screen = AppScreen.LOGIN }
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
}
