package com.example.peca.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.peca.data.TipRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

data class TipUiState(
    val tipText: String = "",
    val isOffline: Boolean = false,
    val isLoading: Boolean = true
)

class TipViewModel(application: Application) : AndroidViewModel(application) {

    private val repo = TipRepository(application)

    val uiState: StateFlow<TipUiState> = repo.getCachedTip()
        .map { tip ->
            if (tip == null) {
                TipUiState(tipText = "", isOffline = false, isLoading = true)
            } else {
                TipUiState(
                    tipText = tip.tipText,
                    isOffline = isStale(tip.cachedAt),
                    isLoading = false
                )
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = TipUiState()
        )

    init {
        // Try to fetch a fresh tip when ViewModel is created
        viewModelScope.launch {
            repo.fetchFreshTip()
        }
    }

    fun refresh() {
        viewModelScope.launch {
            repo.fetchFreshTip()
        }
    }

    private fun isStale(cachedAt: Long): Boolean {
        val cachedDate = Instant.ofEpochMilli(cachedAt)
            .atZone(ZoneId.systemDefault())
            .toLocalDate()
        return cachedDate != LocalDate.now()
    }
}