package com.zybooks.studentapplicationdatabase

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


const val namekey = "student_name"
const val majorkey = "student_major"
const val emailkey = "student_email"
class StudentDetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_student_details)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.maindetail)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val nameEditText: EditText = findViewById(R.id.nameEditText)
        val majorEditText: EditText = findViewById(R.id.majorEditText)
        val emailEditText: EditText = findViewById(R.id.emailEditText)
        val submitButton: Button = findViewById(R.id.submitButton)

        submitButton.setOnClickListener {
            // Get the data entered by the user
            val name = nameEditText.text.toString()
            val major = majorEditText.text.toString()
            val email = emailEditText.text.toString()

            // Create an intent to send data back to the calling activity
            val resultIntent = Intent().apply {
                putExtra(namekey, name)
                putExtra(majorkey, major)
                putExtra(emailkey, email)
            }

            // Set the result and finish the activity
            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }
}