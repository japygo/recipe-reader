package com.japygo.recipereader.presentation.main

import com.japygo.recipereader.core.navigation.Route

data class MainState(
    val currentRoute: Route = Route.Recipe
)

sealed interface MainEvent {
    data class OnNavigate(val route: Route) : MainEvent
}
