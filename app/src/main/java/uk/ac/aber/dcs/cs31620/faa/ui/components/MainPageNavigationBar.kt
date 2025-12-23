package uk.ac.aber.dcs.cs31620.faa.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Pets
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import uk.ac.aber.dcs.cs31620.faa.R
import uk.ac.aber.dcs.cs31620.faa.ui.navigation.Screen
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.outlined.People

/**
 * Creates the navigation bar displayed at the bottom of the screen.
 * Currently has just two items: the Home item and the Cats item.
 * @param navController To pass through the NavHostController since navigation is required
 * @author Chris Loftus
 */
@Composable
fun MainPageNavigationBar(
    navController: NavController
) {

    NavigationBar {
        // Home tab. We could use a loop but for two items seems overkill
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route

        //Home tab
        NavigationBarItem(
            icon = {
                Icon(
                    imageVector = (
                            if (currentRoute == Screen.Home.route)
                                Icons.Filled.Home
                            else
                                Icons.Outlined.Home
                            ),
                    contentDescription = stringResource(id = R.string.home)
                )
            },
            label = { Text(stringResource(id = R.string.home)) },
            selected = currentRoute == Screen.Home.route,
            onClick = {
                doNavigate(Screen.Home.route, navController)
            }
        )

        // Cats tab
        NavigationBarItem(
            icon = {
                Icon(
                    imageVector = (
                            if (currentRoute == Screen.Cats.route)
                                Icons.Filled.Pets
                            else
                                Icons.Outlined.Pets
                            ),
                    contentDescription = stringResource(id = R.string.cats)
                )
            },
            label = { Text(stringResource(id = R.string.cats)) },
            selected = currentRoute == Screen.Cats.route,
            onClick = {
                doNavigate(Screen.Cats.route, navController)
            }
        )

        //Fosterer tab
        NavigationBarItem(
            icon = {
                Icon(
                    imageVector = if (currentRoute == Screen.Fosterer.route)
                        Icons.Filled.People
                    else
                        Icons.Outlined.People,
                    contentDescription = "Fosterers"
                )
            },
            label = {Text("Fosterers")},
            selected = currentRoute == Screen.Fosterer.route,
            onClick = { doNavigate(Screen.Fosterer.route, navController)}
        )
    }
}

private fun doNavigate(
    route: String,
    navController: NavController
){
    navController.navigate(route) {
        popUpTo(navController.graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}