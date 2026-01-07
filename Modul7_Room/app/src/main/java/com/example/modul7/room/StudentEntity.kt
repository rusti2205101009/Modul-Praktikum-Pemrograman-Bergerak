package com.example.modul7.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "students")
class StudentEntity (
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val age: Int
)