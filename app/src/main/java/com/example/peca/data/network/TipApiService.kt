package com.example.peca.data.network

import retrofit2.http.GET

data class AdviceResponse(val slip: AdviceSlip)

data class AdviceSlip(val id: Int, val advice: String)

interface TipApiService {
    @GET("advice")
    suspend fun getAdvice(): AdviceResponse
}