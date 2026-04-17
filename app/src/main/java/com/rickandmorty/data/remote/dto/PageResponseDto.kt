package com.rickandmorty.data.remote.dto

import com.google.gson.annotations.SerializedName

data class PageInfoDto(
    @SerializedName("count") val count: Int,
    @SerializedName("pages") val pages: Int,
    @SerializedName("next") val next: String?,
    @SerializedName("prev") val prev: String?
)

data class CharactersResponseDto(
    @SerializedName("info") val info: PageInfoDto,
    @SerializedName("results") val results: List<CharacterDto>
)

data class EpisodesResponseDto(
    @SerializedName("info") val info: PageInfoDto,
    @SerializedName("results") val results: List<EpisodeDto>
)
