package com.example.examenparcial.network

import com.example.examenparcial.model.Character
import retrofit2.http.GET

interface BobsBurgersApi {
    @GET("characters/")
    suspend fun getCharacters(): List<Character>
}
