package com.rickandmorty.di

import android.content.Context
import androidx.room.Room
import com.rickandmorty.data.local.RickAndMortyDatabase
import com.rickandmorty.data.local.dao.CharacterDao
import com.rickandmorty.data.local.dao.EpisodeDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): RickAndMortyDatabase {
        return Room.databaseBuilder(
            context,
            RickAndMortyDatabase::class.java,
            "rickandmorty_database"
        ).build()
    }

    @Provides
    @Singleton
    fun provideCharacterDao(database: RickAndMortyDatabase): CharacterDao {
        return database.characterDao()
    }

    @Provides
    @Singleton
    fun provideEpisodeDao(database: RickAndMortyDatabase): EpisodeDao {
        return database.episodeDao()
    }
}
