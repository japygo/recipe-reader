package com.japygo.recipereader.core.navigation

import kotlinx.serialization.Serializable

sealed interface Route {
    @Serializable
    data object Home : Route

    @Serializable
    data object Recipe : Route

    @Serializable
    data object Contacts : Route

    @Serializable
    data object Gallery : Route
}
