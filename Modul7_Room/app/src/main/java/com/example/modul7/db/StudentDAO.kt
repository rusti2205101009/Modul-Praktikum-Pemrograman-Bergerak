package com.example.modul7.db

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import com.example.modul7.model.Student

class StudentDAO(context: Context) {
    private val dbHelper = MyDatabaseHelper(context)

    fun insertStudent(name: String, age: Int): Long {
        val db = dbHelper.writableDatabase

        val values = ContentValues().apply {
            put(MyDatabaseHelper.COLUMN_NAME, name)
            put(MyDatabaseHelper.COLUMN_AGE, age)
        }

        val result = db.insert(MyDatabaseHelper.TABLE_NAME, null, values)
        db.close()
        return result
    }

    fun getAllStudents(): List<Student> {
        val students = mutableListOf<Student>()
        val db = dbHelper.readableDatabase

        val cursor: Cursor = db.rawQuery(
            "SELECT * FROM ${MyDatabaseHelper.TABLE_NAME}",
            null
        )

        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getInt(cursor.getColumnIndexOrThrow(MyDatabaseHelper.COLUMN_ID))
                val name = cursor.getString(cursor.getColumnIndexOrThrow(MyDatabaseHelper.COLUMN_NAME))
                val age = cursor.getInt(cursor.getColumnIndexOrThrow(MyDatabaseHelper.COLUMN_AGE))

                students.add(Student(id, name, age))
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return students
    }

    fun updateStudent(id: Int, name: String, age: Int): Int {
        val db = dbHelper.writableDatabase

        val values = ContentValues(). apply {
            put(MyDatabaseHelper.COLUMN_NAME, name)
            put(MyDatabaseHelper.COLUMN_AGE, age)
        }
        val result = db.update(MyDatabaseHelper.TABLE_NAME, values, "${MyDatabaseHelper.COLUMN_ID}=?", arrayOf(id.toString())
        )

        db.close()
        return result
    }

    fun deleteStudent(id: Int): Int {
        val db = dbHelper.writableDatabase

        val result = db.delete(MyDatabaseHelper.TABLE_NAME, "${MyDatabaseHelper.COLUMN_ID}=?", arrayOf(id.toString())
        )
        db.close()
        return result
    }
}