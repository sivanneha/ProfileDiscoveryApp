package com.example.profilediscovery.ui.quote

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.profilediscovery.common.Resource
import com.example.profilediscovery.data.remote.model.QuoteResponse
import com.example.profilediscovery.data.repository.QuoteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class QuoteViewModel(private val repository: QuoteRepository) : ViewModel() {

    private val _quoteState = MutableStateFlow<Resource<QuoteResponse>>(Resource.Loading)
    val quoteState: StateFlow<Resource<QuoteResponse>> = _quoteState.asStateFlow()

    init {
        fetchRandomQuote()
    }

    fun fetchRandomQuote() {
        viewModelScope.launch {
            repository.getRandomQuote().collect { resource ->
                _quoteState.value = resource
            }
        }
    }

    class Factory(private val repository: QuoteRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return QuoteViewModel(repository) as T
        }
    }
}
