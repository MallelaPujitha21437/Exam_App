package com.example.examapp;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class QuizActivity extends AppCompatActivity {

    TextView questionText, questionNumberText;
    RadioGroup optionsGroup;
    RadioButton option1, option2, option3, option4;
    Button nextButton;

    QuestionAnswer.QASet[] questions;
    int currentQuestionIndex = 0;
    int score = 0;
    String selectedTopic = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);


        questionText = findViewById(R.id.questionText);
        questionNumberText = findViewById(R.id.questionNumberText);
        optionsGroup = findViewById(R.id.optionsGroup);
        option1 = findViewById(R.id.option1);
        option2 = findViewById(R.id.option2);
        option3 = findViewById(R.id.option3);
        option4 = findViewById(R.id.option4);
        nextButton = findViewById(R.id.nextButton);


        selectedTopic = getIntent().getStringExtra("selectedTopic");
        questions = QuestionAnswer.getQuestionsByTopic(selectedTopic);

        loadQuestion();

        nextButton.setOnClickListener(v -> {
            int selectedId = optionsGroup.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(this, "Please select an answer", Toast.LENGTH_SHORT).show();
                return;
            }

            RadioButton selectedRadioButton = findViewById(selectedId);
            String userAnswer = selectedRadioButton.getText().toString();
            String correctAnswer = questions[currentQuestionIndex].correctAnswer;

            if (userAnswer.equals(correctAnswer)) {
                score++;
            }

            currentQuestionIndex++;

            if (currentQuestionIndex < questions.length) {
                loadQuestion();
            } else {
                showResult();
            }
        });
    }

    private void loadQuestion() {

        optionsGroup.clearCheck();


        QuestionAnswer.QASet current = questions[currentQuestionIndex];
        questionNumberText.setText("Question " + (currentQuestionIndex + 1) + " of " + questions.length);
        questionText.setText(current.question);
        option1.setText(current.choices[0]);
        option2.setText(current.choices[1]);
        option3.setText(current.choices[2]);
        option4.setText(current.choices[3]);
    }

    private void showResult() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Quiz Finished!");
        builder.setMessage("Your score is " + score + " out of " + questions.length);
        builder.setCancelable(false);
        builder.setPositiveButton("OK", (dialog, which) -> finish());
        builder.show();
    }
}
