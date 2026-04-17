package com.rickandmorty.data.remote.api

import com.rickandmorty.data.remote.dto.CharacterDto
import com.rickandmorty.data.remote.dto.CharactersResponseDto
import com.rickandmorty.data.remote.dto.EpisodeDto
import com.rickandmorty.data.remote.dto.EpisodesResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RickAndMortyApi {

    @GET("character")
    suspend fun getCharacters(
        @Query("page") page: Int
    ): CharactersResponseDto

    @GET("character/{id}")
    suspend fun getCharacterById(
        @Path("id") id: Int
    ): CharacterDto

    @GET("character")
    suspend fun searchCharacters(
        @Query("name") name: String,
        @Query("page") page: Int
    ): CharactersResponseDto

    @GET("character/{ids}")
    suspend fun getCharactersByIds(
        @Path("ids") ids: String
    ): List<CharacterDto>

    @GET("episode")
    suspend fun getEpisodes(
        @Query("page") page: Int
    ): EpisodesResponseDto

    @GET("episode/{id}")
    suspend fun getEpisodeById(
        @Path("id") id: Int
    ): EpisodeDto

    companion object {
        const val BASE_URL = "https://rickandmortyapi.com/api/"
    }
}
