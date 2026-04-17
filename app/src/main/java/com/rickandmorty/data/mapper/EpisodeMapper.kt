package com.rickandmorty.data.mapper

import com.rickandmorty.data.local.entity.EpisodeEntity
import com.rickandmorty.data.remote.dto.EpisodeDto
import com.rickandmorty.domain.model.Episode

fun EpisodeDto.toEntity(): EpisodeEntity {
    return EpisodeEntity(
        id = id,
        name = name,
        airDate = airDate,
        episodeCode = episode,
        characterURLs = characters.joinToString(","),
        url = url,
        created = created
    )
}

fun EpisodeEntity.toDomain(): Episode {
    return Episode(
        id = id,
        name = name,
        airDate = airDate,
        episodeCode = episodeCode,
        characterURLs = characterURLs.split(",").filter { it.isNotEmpty() },
        url = url,
        created = created
    )
}

fun EpisodeDto.toDomain(): Episode {
    return Episode(
        id = id,
        name = name,
        airDate = airDate,
        episodeCode = episode,
        characterURLs = characters,
        url = url,
        created = created
    )
}
