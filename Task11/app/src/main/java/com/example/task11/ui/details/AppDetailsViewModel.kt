package com.example.task11.ui.details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.task11.domain.AppDetailsRepository
import com.example.task11.ui.navigation.AppDetailsRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppDetailsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val appDetailsRepository: AppDetailsRepository,
) : ViewModel() {

    private val appId = savedStateHandle.toRoute<AppDetailsRoute>().appId

    private val _state = MutableStateFlow<AppDetailsState>(AppDetailsState.Loading)
    val state: StateFlow<AppDetailsState> = _state.asStateFlow()

    init {
        observeAppDetails()
        loadAppDetails()
    }

    private fun observeAppDetails() {
        viewModelScope.launch {
            appDetailsRepository.observeAppDetails(appId)
                .catch { _state.value = AppDetailsState.Error }
                .collect { appDetails ->
                    _state.update { current ->
                        AppDetailsState.Content(
                            appDetails = appDetails,
                            descriptionCollapsed = (current as? AppDetailsState.Content)
                                ?.descriptionCollapsed ?: false,
                        )
                    }
                }
        }
    }

    // Данные приходят в стейт через observeAppDetails, здесь обновляем стейт только при ошибке
    fun loadAppDetails() {
        if (_state.value is AppDetailsState.Error) {
            _state.value = AppDetailsState.Loading
        }
        viewModelScope.launch {
            try {
                appDetailsRepository.refreshAppDetails(appId)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                if (_state.value !is AppDetailsState.Content) {
                    _state.value = AppDetailsState.Error
                }
            }
        }
    }

    fun toggleWishlist() {
        viewModelScope.launch {
            appDetailsRepository.toggleWishlist(appId)
        }
    }

    fun toggleDescription() {
        _state.update { current ->
            if (current is AppDetailsState.Content) {
                current.copy(descriptionCollapsed = !current.descriptionCollapsed)
            } else {
                current
            }
        }
    }
}
