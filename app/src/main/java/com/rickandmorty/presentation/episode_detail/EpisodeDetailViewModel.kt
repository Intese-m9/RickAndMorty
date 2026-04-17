package com.rickandmorty.presentation.episode_detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rickandmorty.domain.model.Resource
import com.rickandmorty.domain.usecase.GetCharactersByIdsUseCase
import com.rickandmorty.domain.usecase.GetEpisodeByIdUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EpisodeDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getEpisodeByIdUseCase: GetEpisodeByIdUseCase,
    private val getCharactersByIdsUseCase: GetCharactersByIdsUseCase
) : ViewModel() {

    private val episodeId: Int = checkNotNull(savedStateHandle["episodeId"])

    private val _state = MutableStateFlow(EpisodeDetailState())
    val state: StateFlow<EpisodeDetailState> = _state.asStateFlow()

    init {
        loadEpisode()
    }

    fun loadEpisode() {
        viewModelScope.launch {
            getEpisodeByIdUseCase(episodeId).collect { resource ->
                when (resource) {
                    is Resource.Loading -> {
                        _state.update { it.copy(isLoading = true, error = null) }
                    }
                    is Resource.Success -> {
                        _state.update {
                            it.copy(
                                isLoading = false,
                                episode = resource.data,
                                error = null
                            )
                        }
                        loadCharacters(resource.data.characterURLs)
                    }
                    is Resource.Error -> {
                        _state.update {
                            it.copy(
                                isLoading = false,
                                error = resource.message
                            )
                        }
                    }
                }
            }
        }
    }

    private fun loadCharacters(characterUrls: List<String>) {
        if (characterUrls.isEmpty()) return

        val characterIds = characterUrls.mapNotNull { url ->
            url.substringAfterLast("/").toIntOrNull()
        }

        viewModelScope.launch {
            getCharactersByIdsUseCase(characterIds).collect { resource ->
                when (resource) {
                    is Resource.Loading -> {}
                    is Resource.Success -> {
                        _state.update {
                            it.copy(characters = resource.data)
                        }
                    }
                    is Resource.Error -> {}
                }
            }
        }
    }

    fun refresh() {
        viewModelScope.launch {
            _state.update { it.copy(isRefreshing = true) }
            getEpisodeByIdUseCase(episodeId).collect { resource ->
                when (resource) {
                    is Resource.Loading -> {}
                    is Resource.Success -> {
                        _state.update {
                            it.copy(
                                isRefreshing = false,
                                episode = resource.data,
                                error = null
                            )
                        }
                        loadCharacters(resource.data.characterURLs)
                    }
                    is Resource.Error -> {
                        _state.update {
                            it.copy(
                                isRefreshing = false,
                                error = resource.message
                            )
                        }
                    }
                }
            }
        }
    }
}
