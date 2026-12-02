package com.example.task11.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
data object AppsRoute

@Serializable
data class AppDetailsRoute(val appId: String)
