package com.rickandmorty.presentation.navigation

sealed class Screen(val route: String) {
    data object Episodes : Screen("episodes")
    data object EpisodeDetail : Screen("episode/{episodeId}") {
        fun createRoute(episodeId: Int) = "episode/$episodeId"
    }
    data object CharacterDetail : Screen("character/{characterId}") {
        fun createRoute(characterId: Int) = "character/$characterId"
    }
    data object CharacterSearch : Screen("characters")
}
