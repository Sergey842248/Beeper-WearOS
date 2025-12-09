package com.future.beeper.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.future.beeper.presentation.ui.screens.ChatDetailScreen
import com.future.beeper.presentation.ui.screens.ChatListScreen

/**
 * Navigation routes for the app
 */
object Routes {
    const val CHAT_LIST = "chat_list"
    const val CHAT_DETAIL = "chat_detail"
}

/**
 * Navigation graph for the Beeper WearOS app
 */
@Composable
fun BeeperNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = Routes.CHAT_LIST
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(Routes.CHAT_LIST) {
            ChatListScreen(
                onChatSelected = { chatId ->
                    navController.navigate("${Routes.CHAT_DETAIL}/$chatId/Chat Name") {
                        launchSingleTop = true
                    }
                }
            )
        }
        
        composable(
            route = "${Routes.CHAT_DETAIL}/{chatId}/{chatName}"
        ) { backStackEntry ->
            val chatId = backStackEntry.arguments?.getString("chatId") ?: ""
            val chatName = backStackEntry.arguments?.getString("chatName") ?: ""
            
            ChatDetailScreen(
                chatId = chatId,
                chatName = chatName,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
