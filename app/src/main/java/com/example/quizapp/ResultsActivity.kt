package com.example.quizapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_results)

        val resultNameText = findViewById<TextView>(R.id.resultNameText)
        val scoreText = findViewById<TextView>(R.id.scoreText)
        val newQuizButton = findViewById<Button>(R.id.newQuizButton)
        val finishButton = findViewById<Button>(R.id.finishButton)

        val name = intent.getStringExtra("USER_NAME")
        val score = intent.getIntExtra("SCORE", 0)
        val total = intent.getIntExtra("TOTAL", 0)

        resultNameText.text = "Congratulations $name"
        scoreText.text = "Your Score: $score/$total"

        newQuizButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

        finishButton.setOnClickListener {
            finishAffinity()
        }
    }
}