package com.example.rickandmorty.model

import kotlinx.serialization.Serializable

@Serializable
data class CharacterResponse(
    val info: PageInfo,
    val results: List<CharacterDto>
)

@Serializable
data class PageInfo(
    val count: Int,
    val pages: Int,
    val next: String? = null,
    val prev: String? = null
)

@Serializable
data class CharacterDto(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val gender: String,
    val location: LocationInfo,
    val image: String,
    val episode: List<String> // Список URL эпизодов
)

@Serializable
data class LocationInfo(
    val name: String
)

@Serializable
data class EpisodeDto(
    val id: Int,
    val name: String,
    val episode: String // Например: "S05E10"
)