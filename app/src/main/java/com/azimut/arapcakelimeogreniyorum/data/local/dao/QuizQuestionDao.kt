package com.azimut.arapcakelimeogreniyorum.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.azimut.arapcakelimeogreniyorum.data.local.entity.QuizQuestionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface QuizQuestionDao {
    @Query("SELECT * FROM quiz_questions GROUP BY questionText, quizType ORDER BY RANDOM()")
    fun getAllQuizQuestions(): Flow<List<QuizQuestionEntity>>

    @Query("SELECT * FROM quiz_questions WHERE quizType = :quizType GROUP BY questionText ORDER BY RANDOM()")
    fun getQuizQuestionsByType(quizType: String): Flow<List<QuizQuestionEntity>>

    @Query("SELECT * FROM quiz_questions WHERE category = :category GROUP BY questionText ORDER BY RANDOM()")
    fun getQuizQuestionsByCategory(category: String): Flow<List<QuizQuestionEntity>>

    @Query("SELECT * FROM quiz_questions WHERE difficultyLevel = :difficulty GROUP BY questionText, quizType ORDER BY RANDOM()")
    fun getQuizQuestionsByDifficulty(difficulty: Int): Flow<List<QuizQuestionEntity>>

    @Query("SELECT * FROM quiz_questions WHERE difficultyLevel <= :level GROUP BY questionText, quizType ORDER BY RANDOM()")
    fun getRandomQuestionsByDifficulty(level: Int): Flow<List<QuizQuestionEntity>>

    @Query("SELECT * FROM quiz_questions WHERE difficultyLevel <= :level GROUP BY questionText, quizType ORDER BY RANDOM() LIMIT :limit")
    fun getRandomQuestionsByDifficulty(level: Int, limit: Int): Flow<List<QuizQuestionEntity>>

    @Query("SELECT * FROM quiz_questions WHERE quizType = 'PLACEMENT' GROUP BY questionText ORDER BY RANDOM()")
    fun getPlacementTestQuestions(): Flow<List<QuizQuestionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(questions: List<QuizQuestionEntity>)

    @Query("SELECT COUNT(*) FROM quiz_questions")
    suspend fun getCount(): Int

    @Query("DELETE FROM quiz_questions WHERE id NOT IN (SELECT MIN(id) FROM quiz_questions GROUP BY questionText, quizType)")
    suspend fun deleteDuplicates()
}
