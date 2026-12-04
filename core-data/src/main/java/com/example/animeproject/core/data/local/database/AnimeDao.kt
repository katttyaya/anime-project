package com.example.animeproject.core.data.local.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface AnimeDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(anime: AnimeEntity): Long

    @Query("DELETE FROM favorite_anime WHERE id = :id")
    suspend fun deleteFavoriteById(id: String): Int

    @Query("SELECT * FROM favorite_anime WHERE id = :id")
    suspend fun getFavoriteById(id: String): AnimeEntity?

    @Query("SELECT * FROM favorite_anime")
    fun getAllFavorites(): Flow<List<AnimeEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_anime WHERE id = :id)")
    fun isFavorite(id: String): Flow<Boolean>
}