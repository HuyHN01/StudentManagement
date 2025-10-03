package com.example.studentmanagesystem

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.studentmanagesystem.databinding.ActivityMainBinding
import com.example.studentmanagesystem.ui.classroom.ClassActivity
import com.example.studentmanagesystem.ui.login.LoginActivity
import com.example.studentmanagesystem.ui.student.StudentActivity

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.cardStudent.setOnClickListener {
            val intent = Intent(this, StudentActivity::class.java)
            startActivity(intent)
        }

        binding.cardClass.setOnClickListener {
            val intent = Intent(this, ClassActivity::class.java)
            startActivity(intent)
        }

        binding.btnExit.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
