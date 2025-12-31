package com.example.quizuppro.data.local

import androidx.room.TypeConverter
import com.example.quizuppro.model.Difficulty

class Converters {
    @TypeConverter
    fun fromDifficulty(difficulty: Difficulty): String {
        return difficulty.name
    }

    @TypeConverter
    fun toDifficulty(value: String): Difficulty {
        return Difficulty.valueOf(value)
    }
}
