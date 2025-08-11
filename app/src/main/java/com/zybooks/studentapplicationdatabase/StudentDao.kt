package com.zybooks.studentapplicationdatabase

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface StudentDao {

    // Insert a student into the database
    @Insert
    fun insertStudent(student: Student)

    // Get all students
    @Query("SELECT * FROM students")
    fun getAllStudents(): MutableList<Student>

    // Delete a student
    @Delete
    fun delete(student: Student)

    @Query("DELETE FROM students")
    fun deleteAllStudents()

}