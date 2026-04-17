package com.rickandmorty.domain.usecase

import com.rickandmorty.domain.model.Character
import com.rickandmorty.domain.model.Resource
import com.rickandmorty.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCharacterByIdUseCase @Inject constructor(
    private val repository: CharacterRepository
) {
    operator fun invoke(id: Int): Flow<Resource<Character>> {
        return repository.getCharacterById(id)
    }
}
