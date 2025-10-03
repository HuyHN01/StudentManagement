package com.example.studentmanagesystem.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.studentmanagesystem.data.entity.Classroom

@Dao
interface ClassroomDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(classroom: Classroom)

    @Update
    suspend fun update(classroom: Classroom)

    @Delete
    suspend fun delete(classroom: Classroom)

    @Query("SELECT * FROM classrooms ORDER BY name ASC")
    fun getAllClassrooms(): LiveData<List<Classroom>>

    @Query("UPDATE classrooms SET currentSize = :newSize WHERE id = :classId")
    suspend fun updateCurrentSize(classId: Int, newSize: Int)
}
