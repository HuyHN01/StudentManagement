package com.example.studentmanagesystem.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey

@Entity(
    tableName = "students",
    foreignKeys = [
        ForeignKey(
            entity = Classroom::class,
            parentColumns = ["id"],
            childColumns = ["classId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Student(
    @PrimaryKey(autoGenerate = true) val studentId: Int = 0,
    val studentName: String,
    val studentCode: String,
    val dateOfBirth: String,
    val gender: Boolean, // 0 = nam, 1 = nữ
    val address: String,
    val classId: Int
)
