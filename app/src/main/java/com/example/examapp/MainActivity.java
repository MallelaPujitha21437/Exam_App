package com.example.examapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    TextView totalQuestionsTextView;
    TextView questionTextView;
    Button ansA, ansB, ansC, ansD;
    Button submitBtn;

    int score = 0;
    int totalQuestion;
    int currentQuestionIndex = 0;
    String selectedAnswer = "";

    QuestionAnswer.QASet[] questionSet;
    String[] userAnswers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        totalQuestionsTextView = findViewById(R.id.total_question);
        questionTextView = findViewById(R.id.question);
        ansA = findViewById(R.id.ans_A);
        ansB = findViewById(R.id.ans_B);
        ansC = findViewById(R.id.ans_C);
        ansD = findViewById(R.id.ans_D);
        submitBtn = findViewById(R.id.submit_btn);

        ansA.setOnClickListener(this);
        ansB.setOnClickListener(this);
        ansC.setOnClickListener(this);
        ansD.setOnClickListener(this);
        submitBtn.setOnClickListener(this);

        String topic = getIntent().getStringExtra("selectedTopic");
        questionSet = QuestionAnswer.getQuestionsByTopic(topic);

        if (questionSet == null || questionSet.length == 0) {
            showErrorAndExit("No questions found for the selected topic.");
            return;
        }

        totalQuestion = questionSet.length;
        userAnswers = new String[totalQuestion]; // store answers
        totalQuestionsTextView.setText("Total questions: " + totalQuestion);

        loadNewQuestion();
    }

    @Override
    public void onClick(View view) {
        ansA.setBackgroundColor(Color.WHITE);
        ansB.setBackgroundColor(Color.WHITE);
        ansC.setBackgroundColor(Color.WHITE);
        ansD.setBackgroundColor(Color.WHITE);

        Button clickedButton = (Button) view;

        if (clickedButton.getId() == R.id.submit_btn) {
            userAnswers[currentQuestionIndex] = selectedAnswer;

            if (selectedAnswer.equals(questionSet[currentQuestionIndex].correctAnswer)) {
                score++;
            }

            currentQuestionIndex++;
            loadNewQuestion();
        } else {
            selectedAnswer = clickedButton.getText().toString();
            clickedButton.setBackgroundColor(Color.MAGENTA);
        }
    }

    void loadNewQuestion() {
        if (currentQuestionIndex == totalQuestion) {
            finishQuiz();
            return;
        }

        QuestionAnswer.QASet currentQA = questionSet[currentQuestionIndex];
        questionTextView.setText(currentQA.question);
        ansA.setText(currentQA.choices[0]);
        ansB.setText(currentQA.choices[1]);
        ansC.setText(currentQA.choices[2]);
        ansD.setText(currentQA.choices[3]);

        selectedAnswer = ""; // Reset
    }

    void finishQuiz() {
        Intent intent = new Intent(MainActivity.this, Result.class);
        intent.putExtra("score", score);
        intent.putExtra("total", totalQuestion);
        intent.putExtra("userAnswers", userAnswers);
        intent.putExtra("topic", getIntent().getStringExtra("selectedTopic"));
        startActivity(intent);
        finish();
    }

    void showErrorAndExit(String message) {
        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Error")
                .setMessage(message)
                .setPositiveButton("Exit", (dialog, which) -> finish())
                .setCancelable(false)
                .show();
    }
}
