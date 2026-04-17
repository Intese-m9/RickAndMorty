package com.rickandmorty.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.rickandmorty.data.local.dao.CharacterDao
import com.rickandmorty.data.local.dao.EpisodeDao
import com.rickandmorty.data.local.entity.CharacterEntity
import com.rickandmorty.data.local.entity.EpisodeEntity

@Database(
    entities = [CharacterEntity::class, EpisodeEntity::class],
    version = 1,
    exportSchema = false
)
abstract class RickAndMortyDatabase : RoomDatabase() {
    abstract fun characterDao(): CharacterDao
    abstract fun episodeDao(): EpisodeDao
}
