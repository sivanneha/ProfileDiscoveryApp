package com.example.profilediscovery.data.repository

import com.example.profilediscovery.data.remote.QuoteApiService
import com.example.profilediscovery.data.remote.model.QuoteResponse
import com.example.profilediscovery.common.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class QuoteRepository(private val apiService: QuoteApiService) {
    fun getRandomQuote(): Flow<Resource<QuoteResponse>> = flow {
        emit(Resource.Loading)
        try {
            val response = apiService.getRandomQuote()
            emit(Resource.Success(response))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "Failed to fetch quote"))
        }
    }
}
