package com.example.quizapp

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class QuizActivity : AppCompatActivity() {

    private var currentQuestionIndex = 0
    private var score = 0
    private var isAnswered = false

    private lateinit var questions: List<Question>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        val name = intent.getStringExtra("USER_NAME")

        val nameText = findViewById<TextView>(R.id.nameText)
        val progressBar = findViewById<ProgressBar>(R.id.progressBar)
        val questionText = findViewById<TextView>(R.id.questionText)
        val optionsGroup = findViewById<RadioGroup>(R.id.optionsGroup)

        val option1 = findViewById<RadioButton>(R.id.option1)
        val option2 = findViewById<RadioButton>(R.id.option2)
        val option3 = findViewById<RadioButton>(R.id.option3)
        val option4 = findViewById<RadioButton>(R.id.option4)

        val submitButton = findViewById<Button>(R.id.submitButton)
        val nextButton = findViewById<Button>(R.id.nextButton)

        nameText.text = "Welcome $name"

        // Simple questions
        questions = listOf(
            Question("What is Android?", listOf("OS", "Game", "Browser", "App"), 0),
            Question("Kotlin is used for?", listOf("Android", "Cooking", "Driving", "Gaming"), 0),
            Question("2 + 2 = ?", listOf("3", "4", "5", "6"), 1),
            Question("Sun rises from?", listOf("West", "North", "East", "South"), 2),
            Question("Water freezes at?", listOf("0C", "50C", "100C", "10C"), 0)
        )

        progressBar.max = questions.size

        fun showQuestion() {
            val q = questions[currentQuestionIndex]

            questionText.text = q.questionText
            option1.text = q.options[0]
            option2.text = q.options[1]
            option3.text = q.options[2]
            option4.text = q.options[3]

            optionsGroup.clearCheck()

            option1.setBackgroundColor(Color.TRANSPARENT)
            option2.setBackgroundColor(Color.TRANSPARENT)
            option3.setBackgroundColor(Color.TRANSPARENT)
            option4.setBackgroundColor(Color.TRANSPARENT)

            optionsGroup.isEnabled = true
            for (i in 0 until optionsGroup.childCount) {
                optionsGroup.getChildAt(i).isEnabled = true
            }

            isAnswered = false
            nextButton.isEnabled = false

            progressBar.progress = currentQuestionIndex + 1
        }

        showQuestion()

        submitButton.setOnClickListener {
            if (isAnswered) return@setOnClickListener

            val selectedId = optionsGroup.checkedRadioButtonId

            if (selectedId == -1) {
                Toast.makeText(this, "Select an answer", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            isAnswered = true

            val selectedIndex = optionsGroup.indexOfChild(findViewById(selectedId))
            val correctIndex = questions[currentQuestionIndex].correctAnswerIndex

            val options = listOf(option1, option2, option3, option4)

            options[correctIndex].setBackgroundColor(Color.GREEN)

            if (selectedIndex != correctIndex) {
                options[selectedIndex].setBackgroundColor(Color.RED)
            } else {
                score++
            }

            for (i in 0 until optionsGroup.childCount) {
                optionsGroup.getChildAt(i).isEnabled = false
            }

            nextButton.isEnabled = true
        }

        nextButton.setOnClickListener {
            currentQuestionIndex++

            if (currentQuestionIndex < questions.size) {
                showQuestion()
            } else {
                val intent = Intent(this, ResultsActivity::class.java)
                intent.putExtra("SCORE", score)
                intent.putExtra("TOTAL", questions.size)
                intent.putExtra("USER_NAME", name)
                startActivity(intent)
                finish()
            }
        }
    }
}