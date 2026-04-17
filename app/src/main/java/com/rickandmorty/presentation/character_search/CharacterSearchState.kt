package com.rickandmorty.presentation.character_search

import com.rickandmorty.domain.model.Character

data class CharacterSearchState(
    val isLoading: Boolean = false,
    val characters: List<Character> = emptyList(),
    val error: String? = null,
    val isRefreshing: Boolean = false,
    val currentPage: Int = 1,
    val canLoadMore: Boolean = true,
    val searchQuery: String = "",
    val isSearching: Boolean = false
)
