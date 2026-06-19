package com.example.profilediscovery.data.remote

import com.example.profilediscovery.data.remote.model.QuoteResponse
import retrofit2.http.GET

interface QuoteApiService {
    @GET("quotes/random")
    suspend fun getRandomQuote(): QuoteResponse
}
