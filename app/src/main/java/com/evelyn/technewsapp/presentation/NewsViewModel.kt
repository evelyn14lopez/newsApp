package com.evelyn.technewsapp.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.evelyn.technewsapp.network.NewsApiService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class NewsViewModel : ViewModel() {
    
    private val _uiState = MutableStateFlow<NewsUiState>(NewsUiState.Loading)
    val uiState: StateFlow<NewsUiState> = _uiState
    
    private val apiService = NewsApiService.create()
    
    init {
        loadTopHeadlines()
    }
    
    fun loadTopHeadlines() {
        _uiState.value = NewsUiState.Loading
        
        viewModelScope.launch {
            try {
                val response = apiService.getTopHeadlines(
                    country = "us",
                    category = "technology"
                )
                _uiState.value = NewsUiState.Success(response.articles)
            } catch (e: Exception) {
                _uiState.value = NewsUiState.Error(
                    e.message ?: "Error desconocido"
                )
            }
        }
    }
}
