package com.rickandmorty.data.repository

import com.rickandmorty.data.local.dao.EpisodeDao
import com.rickandmorty.data.mapper.toDomain
import com.rickandmorty.data.mapper.toEntity
import com.rickandmorty.data.remote.api.RickAndMortyApi
import com.rickandmorty.domain.model.Episode
import com.rickandmorty.domain.model.Resource
import com.rickandmorty.domain.repository.EpisodeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class EpisodeRepositoryImpl @Inject constructor(
    private val api: RickAndMortyApi,
    private val episodeDao: EpisodeDao
) : EpisodeRepository {

    override fun getEpisodes(page: Int): Flow<Resource<List<Episode>>> = flow {
        emit(Resource.Loading())
        val offset = (page - 1) * 20
        
        try {
            val response = api.getEpisodes(page)
            val episodes = response.results.map { it.toDomain() }
            episodeDao.insertEpisodes(response.results.map { it.toEntity() })
            emit(Resource.Success(episodes))
        } catch (e: Exception) {
            episodeDao.getEpisodes(offset).collect { cached ->
                if (cached.isNotEmpty()) {
                    emit(Resource.Success(cached.map { it.toDomain() }))
                } else {
                    emit(Resource.Error(e.message ?: "Unknown error"))
                }
            }
        }
    }

    override fun getEpisodeById(id: Int): Flow<Resource<Episode>> = flow {
        emit(Resource.Loading())
        try {
            val response = api.getEpisodeById(id)
            episodeDao.insertEpisode(response.toEntity())
            emit(Resource.Success(response.toDomain()))
        } catch (e: Exception) {
            episodeDao.getEpisodeById(id).collect { cached ->
                if (cached != null) {
                    emit(Resource.Success(cached.toDomain()))
                } else {
                    emit(Resource.Error(e.message ?: "Unknown error"))
                }
            }
        }
    }
}
