package com.rickandmorty.domain.model

data class Episode(
    val id: Int,
    val name: String,
    val airDate: String,
    val episodeCode: String,
    val characterURLs: List<String>,
    val url: String,
    val created: String
)
