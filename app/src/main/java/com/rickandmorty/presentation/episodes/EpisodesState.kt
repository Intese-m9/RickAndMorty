package com.rickandmorty.presentation.episodes

import com.rickandmorty.domain.model.Episode

data class EpisodesState(
    val isLoading: Boolean = false,
    val episodes: List<Episode> = emptyList(),
    val error: String? = null,
    val isRefreshing: Boolean = false,
    val currentPage: Int = 1,
    val canLoadMore: Boolean = true
)
