package com.example.rickandmorty.data

import com.example.rickandmorty.model.CharacterDto
import com.example.rickandmorty.model.CharacterResponse
import com.example.rickandmorty.model.EpisodeDto
import com.example.rickandmorty.network.RickAndMortyApiService

interface RickAndMortyRepository {
    suspend fun getCharacters(page: Int): CharacterResponse
    suspend fun getCharacterWithEpisodes(id: Int): Pair<CharacterDto, List<EpisodeDto>>
}

class NetworkRickAndMortyRepository(
    private val apiService: RickAndMortyApiService
) : RickAndMortyRepository {

    override suspend fun getCharacters(page: Int): CharacterResponse {
        return apiService.getCharacters(page)
    }

    override suspend fun getCharacterWithEpisodes(id: Int): Pair<CharacterDto, List<EpisodeDto>> {
        val character = apiService.getCharacterById(id)

        // Извлекаем ID серий из ссылок
        val episodeIds = character.episode.map { it.substringAfterLast("/") }

        val episodes = when {
            episodeIds.isEmpty() -> emptyList()
            episodeIds.size == 1 -> listOf(apiService.getSingleEpisode(episodeIds.first()))
            else -> apiService.getEpisodes(episodeIds.joinToString(","))
        }
        return Pair(character, episodes)
    }
}