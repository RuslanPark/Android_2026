package com.example.task11.ui.apps

import com.example.task11.domain.AppInfo

sealed interface AppsUiState {
    data object Loading : AppsUiState

    data class Content(val apps: List<AppInfo>) : AppsUiState

    data class Error(val message: String) : AppsUiState
}
