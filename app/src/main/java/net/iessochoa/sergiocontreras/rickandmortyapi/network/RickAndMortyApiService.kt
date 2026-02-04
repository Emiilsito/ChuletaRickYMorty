package net.iessochoa.sergiocontreras.rickandmortyapi.network

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RickAndMortyApiService {

    @GET("character")
    suspend fun getCharacter() : RickAndMortyResponse

    @GET("character/id")
    suspend fun getCharacterId(@Path("id") id: Int): CharacterResults

    @GET("character")
    suspend fun getCharactersByPage(@Query("page") page: Int): RickAndMortyResponse
}