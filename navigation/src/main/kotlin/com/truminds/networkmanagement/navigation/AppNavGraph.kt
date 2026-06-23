package com.truminds.networkmanagement.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.truminds.networkmanagement.feature.home.HomeScreen
import com.truminds.networkmanagement.feature.notifications.NotificationsScreen
import com.truminds.networkmanagement.feature.venue.VenueScreen

// ---------------------------------------------------------------------------
// Route constants
// ---------------------------------------------------------------------------
object Routes {
    const val HOME          = "home"
    const val VENUE         = "venue"
    const val NOTIFICATIONS = "notifications"
    const val AFFECTED_ENTITY   = "affected_entity/{alarmId}"
    const val SUBVENUE_DETAIL   = "subvenue_detail/{subvenueId}"

    fun affectedEntity(alarmId: String)    = "affected_entity/$alarmId"
    fun subvenueDetail(subvenueId: String) = "subvenue_detail/$subvenueId"
}

// ---------------------------------------------------------------------------
// Navigation model assumption — Notifications (§4.8 — unresolved in spec):
//
// Decision: Notifications is reached via the bell icon as a PUSH destination,
// not as a peer bottom-nav tab. Rationale:
//   • The bottom nav has 5 fixed items (Home/Venue/Infra/Network/More) — no
//     Notifications slot exists, so adding one would change the IA.
//   • NotificationsTopBar has a back arrow, which implies push navigation.
//   • Bell icon in both HomeTopBar and VenueTopBar calls onBellClick → this
//     route via navigate(Routes.NOTIFICATIONS).
//
// If the product decision changes to a peer tab, add a Notifications route to
// defaultNavItems and revisit the bottom-nav height for 6 items.
// ---------------------------------------------------------------------------

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Routes.HOME,
    ) {
        composable(Routes.HOME) {
            HomeScreen(
                onAlarmClick = { alarmId ->
                    navController.navigate(Routes.affectedEntity(alarmId))
                },
                onBellClick = {
                    navController.navigate(Routes.NOTIFICATIONS)
                },
                onNavSelect = { route ->
                    if (route != Routes.HOME) {
                        navController.navigate(route) {
                            popUpTo(Routes.HOME) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                },
            )
        }

        composable(Routes.VENUE) {
            VenueScreen(
                onSubvenueClick = { subvenueId ->
                    navController.navigate(Routes.subvenueDetail(subvenueId))
                },
                onBellClick = {
                    navController.navigate(Routes.NOTIFICATIONS)
                },
                onNavSelect = { route ->
                    if (route != Routes.VENUE) {
                        navController.navigate(route) {
                            popUpTo(Routes.HOME) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                },
            )
        }

        composable(Routes.NOTIFICATIONS) {
            NotificationsScreen(
                onBackClick = { navController.popBackStack() },
                onAlarmClick = { alarmId ->
                    navController.navigate(Routes.affectedEntity(alarmId))
                },
            )
        }

        // Stub destination — AffectedEntity screen not yet designed (§4.5)
        composable(
            route = Routes.AFFECTED_ENTITY,
            arguments = listOf(navArgument("alarmId") { type = NavType.StringType }),
        ) { backStack ->
            val alarmId = backStack.arguments?.getString("alarmId").orEmpty()
            StubScreen(label = "Affected Entity\n(Alarm ID: $alarmId)")
        }

        // Stub destination — Sub-venue Detail screen not yet designed (§4.5)
        composable(
            route = Routes.SUBVENUE_DETAIL,
            arguments = listOf(navArgument("subvenueId") { type = NavType.StringType }),
        ) { backStack ->
            val subvenueId = backStack.arguments?.getString("subvenueId").orEmpty()
            StubScreen(label = "Sub-venue Detail\n(Venue ID: $subvenueId)")
        }
    }
}

@Composable
private fun StubScreen(label: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = label)
    }
}
