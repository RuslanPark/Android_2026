package com.example.task11.ui.details

import com.example.task11.domain.AppDetails

sealed interface AppDetailsState {
    data object Loading : AppDetailsState

    data object Error : AppDetailsState

    data class Content(
        val appDetails: AppDetails,
        val descriptionCollapsed: Boolean,
    ) : AppDetailsState {
        val isInWishlist: Boolean get() = appDetails.isInWishlist
    }
}
