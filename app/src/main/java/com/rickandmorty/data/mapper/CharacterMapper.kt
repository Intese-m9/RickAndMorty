package com.rickandmorty.data.mapper

import com.rickandmorty.data.local.entity.CharacterEntity
import com.rickandmorty.data.remote.dto.CharacterDto
import com.rickandmorty.domain.model.Character

fun CharacterDto.toEntity(): CharacterEntity {
    return CharacterEntity(
        id = id,
        name = name,
        status = status,
        species = species,
        type = type,
        gender = gender,
        originName = origin.name,
        locationName = location.name,
        image = image,
        episodeUrls = episode.joinToString(","),
        url = url,
        created = created
    )
}

fun CharacterEntity.toDomain(): Character {
    return Character(
        id = id,
        name = name,
        status = status,
        species = species,
        type = type,
        gender = gender,
        originName = originName,
        locationName = locationName,
        image = image,
        episodeUrls = episodeUrls.split(",").filter { it.isNotEmpty() },
        url = url,
        created = created
    )
}

fun CharacterDto.toDomain(): Character {
    return Character(
        id = id,
        name = name,
        status = status,
        species = species,
        type = type,
        gender = gender,
        originName = origin.name,
        locationName = location.name,
        image = image,
        episodeUrls = episode,
        url = url,
        created = created
    )
}
