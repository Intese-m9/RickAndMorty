package com.rickandmorty.domain.repository

import com.rickandmorty.domain.model.Character
import com.rickandmorty.domain.model.Resource
import kotlinx.coroutines.flow.Flow

interface CharacterRepository {
    fun getCharacters(page: Int): Flow<Resource<List<Character>>>
    fun getCharacterById(id: Int): Flow<Resource<Character>>
    fun searchCharacters(name: String, page: Int): Flow<Resource<List<Character>>>
    fun getCharactersByIds(ids: List<Int>): Flow<Resource<List<Character>>>
}
