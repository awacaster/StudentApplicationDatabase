package com.zybooks.studentapplicationdatabase

import StudentAdapter
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatImageButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var studentRepository: StudentRepository
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: StudentAdapter
    // Declare the ActivityResultLauncher as a class property
    private lateinit var studentDetailLauncher: ActivityResultLauncher<Intent>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        studentRepository = StudentRepository.getInstance(this)
        // Load students from the database
        loadStudents()

        studentDetailLauncher = registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val newstudentName = result.data?.getStringExtra(namekey)
                val newstudentMajor = result.data?.getStringExtra(majorkey)
                val newstudentEmail = result.data?.getStringExtra(emailkey)

                if(newstudentName != null && newstudentMajor != null && newstudentEmail != null)
                {
                    val newStudent = Student(
                        name = newstudentName,
                        major = newstudentMajor,
                        email = newstudentEmail)
                    newStudent?.let { studentRepository.insertStudent(it) }
                }
                loadStudents()

            }

        }


        findViewById<AppCompatImageButton>(R.id.fab_add_student).setOnClickListener {
            // Logic to add a new student (open a dialog or activity)
            addNewStudent()

        }
        findViewById<AppCompatImageButton>(R.id.fab_delete_student).setOnClickListener {

            deleteAllStudents()
            loadStudents()
        }
        findViewById<AppCompatImageButton>(R.id.fab_delete_one_student).setOnClickListener {

            deleteOneStudent()
            loadStudents()
        }

    }

    private fun deleteAllStudents()
    {
        lifecycleScope.launch {

            studentRepository.deleteAllStudents()
        }

    }

    private fun deleteOneStudent()
    {
        val selectedStudent = adapter.getSelectedStudent()
        if (selectedStudent != null) {

            studentRepository.deleteOneStudent(selectedStudent)

        }
    }


    private fun loadStudents() {
        lifecycleScope.launch {
            // Run the database query in a background thread
            val students = withContext(Dispatchers.IO) {
                studentRepository.getAllStudents()
            }

            // Update the UI on the main thread
            adapter = StudentAdapter(students)
            recyclerView.adapter = adapter
        }
    }

    private fun addNewStudent() {


        val intent = Intent(this, StudentDetailsActivity::class.java)
        studentDetailLauncher.launch(intent)

    }


}