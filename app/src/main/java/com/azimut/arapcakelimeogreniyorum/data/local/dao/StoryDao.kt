package com.azimut.arapcakelimeogreniyorum.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.azimut.arapcakelimeogreniyorum.data.local.entity.StoryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface StoryDao {
    @Query("SELECT * FROM stories ORDER BY level ASC, id ASC")
    fun getAllStories(): Flow<List<StoryEntity>>

    @Query("SELECT * FROM stories WHERE level = :level ORDER BY id ASC")
    fun getStoriesByLevel(level: Int): Flow<List<StoryEntity>>

    @Query("SELECT * FROM stories WHERE id = :id")
    fun getStoryById(id: Int): Flow<StoryEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(stories: List<StoryEntity>)

    @Query("UPDATE stories SET isCompleted = :isCompleted WHERE id = :id")
    suspend fun updateStoryProgress(id: Int, isCompleted: Boolean)

    @Query("SELECT COUNT(*) FROM stories")
    suspend fun getCount(): Int

    @Query("DELETE FROM stories WHERE id NOT IN (SELECT MIN(id) FROM stories GROUP BY titleArabic)")
    suspend fun deleteDuplicates()
}
