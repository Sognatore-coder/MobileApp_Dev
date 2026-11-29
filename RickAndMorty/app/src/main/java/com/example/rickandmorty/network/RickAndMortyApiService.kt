package com.example.rickandmorty.network

import com.example.rickandmorty.model.CharacterDto
import com.example.rickandmorty.model.CharacterResponse
import com.example.rickandmorty.model.EpisodeDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RickAndMortyApiService {
    @GET("api/character")
    suspend fun getCharacters(@Query("page") page: Int): CharacterResponse

    @GET("api/character/{id}")
    suspend fun getCharacterById(@Path("id") id: Int): CharacterDto

    @GET("api/episode/{ids}")
    suspend fun getEpisodes(@Path("ids") ids: String): List<EpisodeDto>

    // На случай, если персонаж был только в 1 серии
    @GET("api/episode/{id}")
    suspend fun getSingleEpisode(@Path("id") id: String): EpisodeDto
}
