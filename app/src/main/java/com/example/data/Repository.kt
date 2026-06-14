package com.example.data

import kotlinx.coroutines.flow.Flow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class FitRepository(private val fitDao: FitDao) {

    // Custom Exercises
    val allCustomExercises: Flow<List<CustomExercise>> = fitDao.getAllCustomExercises()

    fun getCustomExercises(routineType: String, dayOfWeek: String): Flow<List<CustomExercise>> {
        return fitDao.getCustomExercises(routineType, dayOfWeek)
    }

    suspend fun insertCustomExercise(exercise: CustomExercise) {
        fitDao.insertCustomExercise(exercise)
    }

    suspend fun deleteCustomExerciseById(id: Int) {
        fitDao.deleteCustomExerciseById(id)
    }


    // Workout Logs
    val allWorkoutLogs: Flow<List<WorkoutLog>> = fitDao.getAllWorkoutLogs()

    fun getWorkoutLogsForDate(date: String): Flow<List<WorkoutLog>> {
        return fitDao.getWorkoutLogsForDate(date)
    }

    suspend fun insertWorkoutLog(log: WorkoutLog) {
        fitDao.insertWorkoutLog(log)
    }

    suspend fun clearWorkoutLogs() {
        fitDao.clearWorkoutLogs()
    }


    // Habit Completions
    val allHabitCompletions: Flow<List<HabitCompletion>> = fitDao.getAllHabitCompletions()

    fun getHabitsForDate(date: String): Flow<List<HabitCompletion>> {
        return fitDao.getHabitsForDate(date)
    }

    suspend fun insertHabitCompletion(completion: HabitCompletion) {
        fitDao.insertHabitCompletion(completion)
    }

    suspend fun deleteHabitCompletion(date: String, habitName: String) {
        fitDao.deleteHabitCompletion(date, habitName)
    }


    // Water Logs
    val allWaterLogs: Flow<List<WaterLog>> = fitDao.getAllWaterLogs()

    fun getWaterLogForDate(date: String): Flow<WaterLog?> {
        return fitDao.getWaterLogForDate(date)
    }

    suspend fun updateWaterLog(date: String, incrementGlasses: Int) {
        // We'll read the first log, then insert/update it
        // To be safe inside a repository, we can pass it or perform standard updates.
        // Let's create an upsert or let the ViewModel fetch-then-pass.
    }
    
    suspend fun insertWaterLog(waterLog: WaterLog) = fitDao.insertWaterLog(waterLog)


    // Challenges
    val activeChallenge: Flow<ChallengeProgress?> = fitDao.getActiveChallenge()
    val allChallenges: Flow<List<ChallengeProgress>> = fitDao.getAllChallenges()

    suspend fun startNewChallenge(challenge: ChallengeProgress) {
        fitDao.deactivateAllChallenges()
        fitDao.insertChallenge(challenge)
    }

    suspend fun cancelActiveChallenge() {
        fitDao.deactivateAllChallenges()
    }

    // Completion Dates
    val allCompletionDates: Flow<List<CompletionDate>> = fitDao.getAllCompletionDates()

    suspend fun insertCompletionDate(completionDate: CompletionDate) {
        fitDao.insertCompletionDate(completionDate)
    }

    suspend fun deleteCompletionDate(date: String) {
        fitDao.deleteCompletionDate(date)
    }

    suspend fun clearAllCompletionDates() {
        fitDao.clearAllCompletionDates()
    }


    // Calorie Tracker
    fun getCalorieLogsForDate(date: String): Flow<List<CalorieLog>> {
        return fitDao.getCalorieLogsForDate(date)
    }

    suspend fun insertCalorieLog(log: CalorieLog) {
        fitDao.insertCalorieLog(log)
    }

    suspend fun deleteCalorieLog(id: Int) {
        fitDao.deleteCalorieLog(id)
    }

    val allCalorieLogs: Flow<List<CalorieLog>> = fitDao.getAllCalorieLogs()


    // Helper functions
    fun getTodayString(): String {
        return SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
    }
}
