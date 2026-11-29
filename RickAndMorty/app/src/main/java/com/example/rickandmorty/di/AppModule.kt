package com.example.rickandmorty.di

import com.example.rickandmorty.data.NetworkRickAndMortyRepository
import com.example.rickandmorty.data.RickAndMortyRepository
import com.example.rickandmorty.network.RickAndMortyApiService
import com.example.rickandmorty.ui.screens.detail.CharacterDetailViewModel
import com.example.rickandmorty.ui.screens.list.CharacterListViewModel
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor

val appModule = module {
    single {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BASIC
        }
        val client = OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()

        val json = Json { ignoreUnknownKeys = true }
        Retrofit.Builder()
            .baseUrl("https://rickandmortyapi.com")
            .client(client)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(RickAndMortyApiService::class.java)
    }

    single<RickAndMortyRepository> { NetworkRickAndMortyRepository(get()) }

    viewModel { CharacterListViewModel(get()) }
    viewModel { (characterId: Int) -> CharacterDetailViewModel(characterId, get()) }
}
