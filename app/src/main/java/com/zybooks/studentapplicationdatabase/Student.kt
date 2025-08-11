package com.zybooks.studentapplicationdatabase

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "students")
data class Student(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val major: String,
    val email: String
    ){
}

