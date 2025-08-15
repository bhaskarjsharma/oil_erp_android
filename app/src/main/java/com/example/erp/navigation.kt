package com.example.erp

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument


@Composable
fun NavigationHost(navController: NavHostController,
                   modifier: Modifier = Modifier){

    NavHost(
        navController = navController,
        startDestination = HomePage.route,
        modifier = modifier
    ){
        composable(route = HomePage.route) {
            HomeScreen(
                navProfile = { navController.navigateSingleTopTo(route = CompProfile.route) },
                navLeader = { navController.navigateSingleTopTo(route = WebView.route) },
                navETender = { navController.navigateSingleTopTo(route = WebView.route) },
                navVIM = { navController.navigateSingleTopTo(route = WebView.route) },
                navTender = { navController.navigateSingleTopTo(route = WebView.route) },
                navFinRep = { navController.navigateSingleTopTo(route = WebView.route) },
                navVendor = { navController.navigateSingleTopTo(route = WebView.route) },
                navCSR = { navController.navigateSingleTopTo(route = WebView.route) },
                navContact = { navController.navigateSingleTopTo(route = WebView.route) },
                navPolicy = { navController.navigateSingleTopTo(route = WebView.route) },
                navAbout = { navController.navigateSingleTopTo(route = WebView.route) },
                navLogin = { navController.navigateSingleTopTo(route = Login.route) },
            )
        }
        composable(route = CompProfile.route) { CompanyProfileScreen() }
        composable(route = Login.route) {
            LoginScreen(
                onNavigateToWebView = { url -> navController.navigateToWebView(url) },
            )
        }
        composable(
            route = "${WebView.route}/{${WebView.urlArg}}",
            arguments = listOf(navArgument(WebView.urlArg) { type = NavType.StringType })
        ) { backStackEntry ->
            val url = backStackEntry.arguments?.getString(WebView.urlArg) ?: ""
            WebViewScreen(url)
        }
    }
}

fun NavHostController.navigateSingleTopTo(route: String) =
    this.navigate(route) {
        // Pop up to the start destination of the graph to
        // avoid building up a large stack of destinations
        // on the back stack as users select items
        popUpTo(
            this@navigateSingleTopTo.graph.findStartDestination().id
        ) {
            saveState = true
        }
        // Avoid multiple copies of the same destination when
        // reselecting the same item
        launchSingleTop = true
        // Restore state when reselecting a previously selected item
        restoreState = true
    }

private fun NavHostController.navigateToWebView(url: String) {
    this.navigateSingleTopTo("${WebView.route}/$url")
}


object HomePage { const val route = "home" }
object CompProfile { const val route = "company_profile" }
object Login { const val route = "login" }
object WebView {
    const val route = "webview"
    const val urlArg = "url"
}