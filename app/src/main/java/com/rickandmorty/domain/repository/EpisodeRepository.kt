package com.rickandmorty.domain.repository

import com.rickandmorty.domain.model.Episode
import com.rickandmorty.domain.model.Resource
import kotlinx.coroutines.flow.Flow

interface EpisodeRepository {
    fun getEpisodes(page: Int): Flow<Resource<List<Episode>>>
    fun getEpisodeById(id: Int): Flow<Resource<Episode>>
}
