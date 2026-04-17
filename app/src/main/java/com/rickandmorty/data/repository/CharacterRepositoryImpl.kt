package com.rickandmorty.data.repository

import com.rickandmorty.data.local.dao.CharacterDao
import com.rickandmorty.data.mapper.toDomain
import com.rickandmorty.data.mapper.toEntity
import com.rickandmorty.data.remote.api.RickAndMortyApi
import com.rickandmorty.domain.model.Character
import com.rickandmorty.domain.model.Resource
import com.rickandmorty.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    private val api: RickAndMortyApi,
    private val characterDao: CharacterDao
) : CharacterRepository {

    override fun getCharacters(page: Int): Flow<Resource<List<Character>>> {
        val offset = (page - 1) * 20

        return flow {
            emit(Resource.Loading())
            try {
                val response = api.getCharacters(page)
                val domainCharacters = response.results.map { it.toDomain() }

                characterDao.insertCharacters(response.results.map { it.toEntity() })


                emit(Resource.Success(domainCharacters))
            } catch (e: Exception) {
                characterDao.getCharacters(offset).collect { cached ->
                    if (cached.isNotEmpty()) {
                        emit(Resource.Success(cached.map { it.toDomain() }))
                    } else {
                        emit(Resource.Error(e.message ?: "Unknown error"))
                    }
                }
            }
        }
    }

    override fun getCharacterById(id: Int): Flow<Resource<Character>> = flow {
        emit(Resource.Loading())
        try {
            val response = api.getCharacterById(id)
            characterDao.insertCharacter(response.toEntity())
            emit(Resource.Success(response.toDomain()))
        } catch (e: Exception) {
            characterDao.getCharacterById(id).collect { cached ->
                if (cached != null) {
                    emit(Resource.Success(cached.toDomain()))
                } else {
                    emit(Resource.Error(e.message ?: "Unknown error"))
                }
            }
        }
    }

    override fun searchCharacters(name: String, page: Int): Flow<Resource<List<Character>>> = flow {
        emit(Resource.Loading())
        val offset = (page - 1) * 20
        
        try {
            val response = api.searchCharacters(name, page)
            val characters = response.results.map { it.toDomain() }
            emit(Resource.Success(characters))
        } catch (e: Exception) {
            characterDao.searchCharacters(name, offset).collect { cached ->
                if (cached.isNotEmpty()) {
                    emit(Resource.Success(cached.map { it.toDomain() }))
                } else {
                    emit(Resource.Error(e.message ?: "Unknown error"))
                }
            }
        }
    }

    override fun getCharactersByIds(ids: List<Int>): Flow<Resource<List<Character>>> = flow {
        emit(Resource.Loading())
        try {
            val idsString = ids.joinToString(",")
            val response = api.getCharactersByIds(idsString)
            val characters = response.map { it.toDomain() }
            emit(Resource.Success(characters))
        } catch (e: Exception) {
            characterDao.getCharactersByIds(ids).collect { cached ->
                if (cached.isNotEmpty()) {
                    emit(Resource.Success(cached.map { it.toDomain() }))
                } else {
                    emit(Resource.Error(e.message ?: "Unknown error"))
                }
            }
        }
    }
}
