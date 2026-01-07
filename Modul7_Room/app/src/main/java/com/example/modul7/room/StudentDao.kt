package com.example.modul7.room

import androidx.room.*

@Dao

interface StudentDao {
    @Insert
    suspend fun insert(student: StudentEntity)

    @Query("SELECT * FROM students")
    suspend fun getAll(): List<StudentEntity>

    @Update
    suspend fun update(student: StudentEntity)

    @Delete
    suspend fun delete(student: StudentEntity)
}