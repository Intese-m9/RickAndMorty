package com.rickandmorty.presentation.character_search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rickandmorty.domain.model.Resource
import com.rickandmorty.domain.usecase.GetCharactersUseCase
import com.rickandmorty.domain.usecase.SearchCharactersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharacterSearchViewModel @Inject constructor(
    private val getCharactersUseCase: GetCharactersUseCase,
    private val searchCharactersUseCase: SearchCharactersUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(CharacterSearchState())
    val state: StateFlow<CharacterSearchState> = _state.asStateFlow()

    private var searchJob: Job? = null

    init {
        loadCharacters()
    }

    fun loadCharacters() {
        viewModelScope.launch {
            getCharactersUseCase(1).collect { resource ->
                when (resource) {
                    is Resource.Loading -> {
                        _state.update { it.copy(isLoading = true, error = null) }
                    }
                    is Resource.Success -> {
                        _state.update {
                            it.copy(
                                isLoading = false,
                                characters = resource.data,
                                currentPage = 1,
                                canLoadMore = true,
                                error = null,
                                searchQuery = ""
                            )
                        }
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

    fun onSearchQueryChange(query: String) {
        _state.update { it.copy(searchQuery = query) }
        
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(500)
            if (query.isNotEmpty()) {
                searchCharacters(query)
            } else {
                loadCharacters()
            }
        }
    }

    private fun searchCharacters(name: String) {
        viewModelScope.launch {
            _state.update { it.copy(isSearching = true) }
            searchCharactersUseCase(name, 1).collect { resource ->
                when (resource) {
                    is Resource.Loading -> {
                        _state.update { it.copy(isLoading = true, error = null) }
                    }
                    is Resource.Success -> {
                        _state.update {
                            it.copy(
                                isLoading = false,
                                isSearching = false,
                                characters = resource.data,
                                currentPage = 1,
                                canLoadMore = true,
                                error = null
                            )
                        }
                    }
                    is Resource.Error -> {
                        _state.update {
                            it.copy(
                                isLoading = false,
                                isSearching = false,
                                error = resource.message
                            )
                        }
                    }
                }
            }
        }
    }

    fun refresh() {
        viewModelScope.launch {
            _state.update { it.copy(isRefreshing = true) }
            val query = _state.value.searchQuery
            if (query.isNotEmpty()) {
                searchCharactersUseCase(query, 1).collect { resource ->
                    when (resource) {
                        is Resource.Loading -> {}
                        is Resource.Success -> {
                            _state.update {
                                it.copy(
                                    isRefreshing = false,
                                    characters = resource.data,
                                    currentPage = 1,
                                    canLoadMore = true,
                                    error = null
                                )
                            }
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
            } else {
                getCharactersUseCase(1).collect { resource ->
                    when (resource) {
                        is Resource.Loading -> {}
                        is Resource.Success -> {
                            _state.update {
                                it.copy(
                                    isRefreshing = false,
                                    characters = resource.data,
                                    currentPage = 1,
                                    canLoadMore = true,
                                    error = null
                                )
                            }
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

    fun loadMore() {
        val currentState = _state.value
        if (currentState.isLoading || !currentState.canLoadMore) return

        val query = currentState.searchQuery
        val nextPage = currentState.currentPage + 1

        viewModelScope.launch {
            if (query.isNotEmpty()) {
                searchCharactersUseCase(query, nextPage).collect { resource ->
                    when (resource) {
                        is Resource.Loading -> {
                            _state.update { it.copy(isLoading = true) }
                        }
                        is Resource.Success -> {
                            _state.update {
                                it.copy(
                                    isLoading = false,
                                    characters = it.characters + resource.data,
                                    currentPage = nextPage,
                                    canLoadMore = resource.data.isNotEmpty()
                                )
                            }
                        }
                        is Resource.Error -> {
                            _state.update {
                                it.copy(
                                    isLoading = false,
                                    canLoadMore = false
                                )
                            }
                        }
                    }
                }
            } else {
                getCharactersUseCase(nextPage).collect { resource ->
                    when (resource) {
                        is Resource.Loading -> {
                            _state.update { it.copy(isLoading = true) }
                        }
                        is Resource.Success -> {
                            _state.update {
                                it.copy(
                                    isLoading = false,
                                    characters = it.characters + resource.data,
                                    currentPage = nextPage,
                                    canLoadMore = resource.data.isNotEmpty()
                                )
                            }
                        }
                        is Resource.Error -> {
                            _state.update {
                                it.copy(
                                    isLoading = false,
                                    canLoadMore = false
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
