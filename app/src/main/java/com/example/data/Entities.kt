package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "custom_exercises")
data class CustomExercise(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val sets: Int,
    val reps: String,
    val executionFocus: String,
    val routineType: String, // "Morning" or "Evening"
    val dayOfWeek: String   // "Monday", "Tuesday", "Wednesday", etc.
)

@Entity(tableName = "workout_logs")
data class WorkoutLog(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val date: String, // "YYYY-MM-DD"
    val sessionType: String, // "Morning" (Bodyweight), "Evening" (Dumbbell), "Recovery" (Sunday)
    val completedExercisesCount: Int,
    val durationSeconds: Int,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "habit_completions")
data class HabitCompletion(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val date: String, // "YYYY-MM-DD"
    val habitName: String, // e.g., "Deep Sleep (7-8 hours)", "Vegetarian Protein (Paneer/Milk/Soya)", "No Sugar & Fast Food", "Intra-Workout Hydration"
    val completed: Boolean
)

@Entity(tableName = "water_logs")
data class WaterLog(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val date: String, // "YYYY-MM-DD"
    val glassesDrunk: Int // Target: 8 glasses (roughly 250ml each or 2-4 Liters standard)
)

@Entity(tableName = "challenge_progress")
data class ChallengeProgress(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val challengeType: String, // "7_DAY", "30_DAY", "60_DAY", "90_DAY", "CUSTOM"
    val startDate: String, // "YYYY-MM-DD"
    val durationDays: Int,
    val isActive: Boolean = true
)

@Entity(tableName = "completion_dates")
data class CompletionDate(
    @PrimaryKey val date: String, // "YYYY-MM-DD" (Unique)
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "calorie_logs")
data class CalorieLog(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val date: String, // "YYYY-MM-DD"
    val foodName: String,
    val calories: Int,
    val proteinGrams: Int = 0,
    val timestamp: Long = System.currentTimeMillis()
)
