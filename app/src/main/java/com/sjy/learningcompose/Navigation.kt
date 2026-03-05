package com.sjy.learningcompose

import androidx.compose.runtime.*

enum class Screen {
    MainMenu,
    Robot,
    ProfileCard
}

@Composable
fun AppNavigation() {
    var currentScreen by remember { mutableStateOf(Screen.MainMenu) }

    when (currentScreen) {
        Screen.MainMenu -> MainMenuScreen(
            onNavigateToRobot = { currentScreen = Screen.Robot },
            onNavigateToIdCard = { currentScreen = Screen.ProfileCard }
        )
        Screen.Robot -> RobotScreen(
            onNavigateBack = { currentScreen = Screen.MainMenu }
        )
        Screen.ProfileCard -> ProfileCardScreen(
            onNavigateBack = { currentScreen = Screen.MainMenu }
        )
    }
}
