package com.rickandmorty.domain.usecase

import com.rickandmorty.domain.model.Episode
import com.rickandmorty.domain.model.Resource
import com.rickandmorty.domain.repository.EpisodeRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetEpisodeByIdUseCase @Inject constructor(
    private val repository: EpisodeRepository
) {
    operator fun invoke(id: Int): Flow<Resource<Episode>> {
        return repository.getEpisodeById(id)
    }
}
