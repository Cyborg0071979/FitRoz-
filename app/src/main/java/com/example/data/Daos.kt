package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface FitDao {

    // Custom Exercises
    @Query("SELECT * FROM custom_exercises")
    fun getAllCustomExercises(): Flow<List<CustomExercise>>

    @Query("SELECT * FROM custom_exercises WHERE routineType = :routineType AND (dayOfWeek = :dayOfWeek OR dayOfWeek = 'All')")
    fun getCustomExercises(routineType: String, dayOfWeek: String): Flow<List<CustomExercise>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCustomExercise(exercise: CustomExercise)

    @Query("DELETE FROM custom_exercises WHERE id = :id")
    suspend fun deleteCustomExerciseById(id: Int)


    // Workout Logs
    @Query("SELECT * FROM workout_logs ORDER BY date DESC")
    fun getAllWorkoutLogs(): Flow<List<WorkoutLog>>

    @Query("SELECT * FROM workout_logs WHERE date = :date")
    fun getWorkoutLogsForDate(date: String): Flow<List<WorkoutLog>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWorkoutLog(log: WorkoutLog)

    @Query("DELETE FROM workout_logs")
    suspend fun clearWorkoutLogs()


    // Habit Completions
    @Query("SELECT * FROM habit_completions WHERE date = :date")
    fun getHabitsForDate(date: String): Flow<List<HabitCompletion>>

    @Query("SELECT * FROM habit_completions ORDER BY date DESC")
    fun getAllHabitCompletions(): Flow<List<HabitCompletion>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHabitCompletion(completion: HabitCompletion)

    @Query("DELETE FROM habit_completions WHERE date = :date AND habitName = :habitName")
    suspend fun deleteHabitCompletion(date: String, habitName: String)


    // Water Tracker
    @Query("SELECT * FROM water_logs WHERE date = :date LIMIT 1")
    fun getWaterLogForDate(date: String): Flow<WaterLog?>

    @Query("SELECT * FROM water_logs ORDER BY date DESC")
    fun getAllWaterLogs(): Flow<List<WaterLog>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWaterLog(waterLog: WaterLog)


    // Challenges
    @Query("SELECT * FROM challenge_progress WHERE isActive = 1 LIMIT 1")
    fun getActiveChallenge(): Flow<ChallengeProgress?>

    @Query("SELECT * FROM challenge_progress ORDER BY startDate DESC")
    fun getAllChallenges(): Flow<List<ChallengeProgress>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChallenge(challenge: ChallengeProgress)

    @Query("UPDATE challenge_progress SET isActive = 0")
    suspend fun deactivateAllChallenges()

    // Completion Dates
    @Query("SELECT * FROM completion_dates ORDER BY date DESC")
    fun getAllCompletionDates(): Flow<List<CompletionDate>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCompletionDate(completionDate: CompletionDate)

    @Query("DELETE FROM completion_dates WHERE date = :date")
    suspend fun deleteCompletionDate(date: String)

    @Query("DELETE FROM completion_dates")
    suspend fun clearAllCompletionDates()


    // Calorie Tracker Logs
    @Query("SELECT * FROM calorie_logs WHERE date = :date ORDER BY timestamp DESC")
    fun getCalorieLogsForDate(date: String): Flow<List<CalorieLog>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCalorieLog(log: CalorieLog)

    @Query("DELETE FROM calorie_logs WHERE id = :id")
    suspend fun deleteCalorieLog(id: Int)

    @Query("SELECT * FROM calorie_logs ORDER BY date DESC")
    fun getAllCalorieLogs(): Flow<List<CalorieLog>>
}
