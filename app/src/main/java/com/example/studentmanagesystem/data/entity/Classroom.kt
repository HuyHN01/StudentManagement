package com.example.studentmanagesystem.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "classrooms")
data class Classroom(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val description: String? = null,
    val currentSize: Int = 0,
    val maxSize: Int
)
