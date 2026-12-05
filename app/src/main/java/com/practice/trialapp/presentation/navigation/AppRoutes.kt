package com.practice.trialapp.presentation.navigation

import kotlinx.serialization.Serializable

sealed interface AppRoutes {
    @Serializable
    data object Screen1 : AppRoutes
    @Serializable
    data object  Screen2 : AppRoutes
    @Serializable
    data object Screen3 : AppRoutes
    @Serializable
    data object Screen4 : AppRoutes

}