package com.unac.albumpanini2026

import retrofit2.http.GET
import retrofit2.http.Query

interface SportsApiService {

    @GET("searchplayers.php")
    suspend fun buscarJugador(
        @Query("p") nombre: String
    ): PlayerResponse
}