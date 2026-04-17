package com.rickandmorty.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.rickandmorty.presentation.character_detail.CharacterDetailScreen
import com.rickandmorty.presentation.character_search.CharacterSearchScreen
import com.rickandmorty.presentation.episode_detail.EpisodeDetailScreen
import com.rickandmorty.presentation.episodes.EpisodesScreen

@Composable
fun AppNavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Episodes.route
    ) {
        composable(route = Screen.Episodes.route) {
            EpisodesScreen(
                onEpisodeClick = { episodeId ->
                    navController.navigate(Screen.EpisodeDetail.createRoute(episodeId))
                }
            )
        }

        composable(
            route = Screen.EpisodeDetail.route,
            arguments = listOf(
                navArgument("episodeId") { type = NavType.IntType }
            )
        ) {
            EpisodeDetailScreen(
                onBackClick = { navController.popBackStack() },
                onCharacterClick = { characterId ->
                    navController.navigate(Screen.CharacterDetail.createRoute(characterId))
                }
            )
        }

        composable(
            route = Screen.CharacterDetail.route,
            arguments = listOf(
                navArgument("characterId") { type = NavType.IntType }
            )
        ) {
            CharacterDetailScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(route = Screen.CharacterSearch.route) {
            CharacterSearchScreen(
                onCharacterClick = { characterId ->
                    navController.navigate(Screen.CharacterDetail.createRoute(characterId))
                }
            )
        }
    }
}
