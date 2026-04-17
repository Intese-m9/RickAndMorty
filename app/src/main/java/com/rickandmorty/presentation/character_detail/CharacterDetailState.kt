package com.rickandmorty.presentation.character_detail

import com.rickandmorty.domain.model.Character

data class CharacterDetailState(
    val isLoading: Boolean = false,
    val character: Character? = null,
    val error: String? = null,
    val isRefreshing: Boolean = false
)
