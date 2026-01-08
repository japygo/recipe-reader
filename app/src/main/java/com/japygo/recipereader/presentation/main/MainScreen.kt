package com.japygo.recipereader.presentation.main

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.japygo.recipereader.core.navigation.Route
import com.japygo.recipereader.presentation.contacts.ContactsScreen
import com.japygo.recipereader.presentation.gallery.GalleryScreen
import com.japygo.recipereader.presentation.home.HomeScreen
import com.japygo.recipereader.presentation.recipe.RecipeListScreen

@Composable
fun MainScreen(
    viewModel: MainViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        bottomBar = {
            BottomNavigationBar(
                currentRoute = state.currentRoute,
                onNavigate = { route -> viewModel.onEvent(MainEvent.OnNavigate(route)) },
            )
        },
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            when (state.currentRoute) {
                Route.Recipe -> RecipeListScreen()
                Route.Contacts -> ContactsScreen()
                Route.Gallery -> GalleryScreen()
                Route.Home -> HomeScreen(
                    onNavigateToRecipe = { viewModel.onEvent(MainEvent.OnNavigate(Route.Recipe)) },
                    onNavigateToContacts = { viewModel.onEvent(MainEvent.OnNavigate(Route.Contacts)) },
                    onNavigateToGallery = { viewModel.onEvent(MainEvent.OnNavigate(Route.Gallery)) },
                )
            }
        }
    }
}

@Composable
fun BottomNavigationBar(
    currentRoute: Route,
    onNavigate: (Route) -> Unit,
) {
    NavigationBar {
        val items = listOf(
            NavigationItem(Route.Recipe, "Recipe", Icons.Default.Home),
            NavigationItem(Route.Contacts, "Contacts", Icons.Default.Person),
            NavigationItem(Route.Gallery, "Gallery", Icons.Default.DateRange),
        )

        items.forEach { item ->
            NavigationBarItem(
                selected = currentRoute == item.route,
                onClick = { onNavigate(item.route) },
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label) },
            )
        }
    }
}

data class NavigationItem(
    val route: Route,
    val label: String,
    val icon: ImageVector,
)
