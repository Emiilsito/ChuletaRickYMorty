package net.iessochoa.sergiocontreras.rickandmortyapi.data

import kotlinx.serialization.json.Json
import net.iessochoa.sergiocontreras.rickandmortyapi.network.CharacterResults
import net.iessochoa.sergiocontreras.rickandmortyapi.network.RickAndMortyApiService
import net.iessochoa.sergiocontreras.rickandmortyapi.network.RickAndMortyResponse
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlin.getValue
import kotlin.jvm.java

object RickAndMortyRepository {

    private const val BASE_URL = "https://rickandmortyapi.com/api/"

    private val json = Json {
        ignoreUnknownKeys = true
    }

    //Empezamos a inicializar primero Retrofit, siempre lazy.
    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .baseUrl(BASE_URL)
            .build()
    }

    private val retrofitService: RickAndMortyApiService by lazy {
        retrofit.create(RickAndMortyApiService::class.java)
    }

    suspend fun getCharacter(): RickAndMortyResponse {
        return retrofitService.getCharacter()
    }

    suspend fun getCharacterById(id: Int): CharacterResults {
        return retrofitService.getCharacterId(id)
    }

    suspend fun getCharacterByPage(page: Int) : RickAndMortyResponse {
        return retrofitService.getCharactersByPage(page)
    }

}