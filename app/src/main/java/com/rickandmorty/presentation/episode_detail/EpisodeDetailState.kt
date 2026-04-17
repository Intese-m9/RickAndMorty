package com.rickandmorty.presentation.episode_detail

import com.rickandmorty.domain.model.Character
import com.rickandmorty.domain.model.Episode

data class EpisodeDetailState(
    val isLoading: Boolean = false,
    val episode: Episode? = null,
    val characters: List<Character> = emptyList(),
    val error: String? = null,
    val isRefreshing: Boolean = false
)
