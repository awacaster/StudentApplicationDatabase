package com.zybooks.studentapplicationdatabase

import android.content.Context
import androidx.room.Room


class StudentRepository private constructor(context: Context) {

    companion object {
        private var instance: StudentRepository? = null

        fun getInstance(context: Context): StudentRepository {
            if (instance == null) {
                instance = StudentRepository(context)
            }
            return instance!!
        }
    }

    private val database : StudentDatabase = Room.databaseBuilder(
        context.applicationContext,
        StudentDatabase::class.java,
        "student_database.db"
    )
        .allowMainThreadQueries()
        .build()

    private val studentDao = database.studentDao()

    // Provide access to your DAO methods
    fun getAllStudents() = studentDao.getAllStudents()

    fun insertStudent(student: Student) = studentDao.insertStudent(student)

    fun deleteAllStudents() = studentDao.deleteAllStudents()

    fun deleteOneStudent(student: Student) = studentDao.delete(student)


}
