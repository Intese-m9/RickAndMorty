package com.rickandmorty.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.rickandmorty.data.local.entity.CharacterEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CharacterDao {

    @Query("SELECT * FROM characters ORDER BY id ASC LIMIT 20 OFFSET :offset")
    fun getCharacters(offset: Int): Flow<List<CharacterEntity>>

    @Query("SELECT * FROM characters WHERE id = :id")
    fun getCharacterById(id: Int): Flow<CharacterEntity?>

    @Query("SELECT * FROM characters WHERE name LIKE '%' || :name || '%' ORDER BY id ASC LIMIT 20 OFFSET :offset")
    fun searchCharacters(name: String, offset: Int): Flow<List<CharacterEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCharacters(characters: List<CharacterEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCharacter(character: CharacterEntity)

    @Query("SELECT * FROM characters WHERE id IN (:ids)")
    fun getCharactersByIds(ids: List<Int>): Flow<List<CharacterEntity>>

    @Query("DELETE FROM characters")
    suspend fun clearAll()
}
