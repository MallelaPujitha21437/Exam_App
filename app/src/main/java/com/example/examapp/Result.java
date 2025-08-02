package com.example.examapp;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;
import java.util.Map;

public class Result extends AppCompatActivity {

    LinearLayout resultContainer;
    TextView scoreView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        resultContainer = findViewById(R.id.resultContainer);
        scoreView = findViewById(R.id.scoreView);

        int score = getIntent().getIntExtra("score", 0);
        int total = getIntent().getIntExtra("total", 0);
        String[] userAnswers = getIntent().getStringArrayExtra("userAnswers");
        String topic = getIntent().getStringExtra("topic");

        QuestionAnswer.QASet[] questions = QuestionAnswer.getQuestionsByTopic(topic);

        scoreView.setText("Your Score: " + score + "/" + total);

        for (int i = 0; i < questions.length; i++) {
            QuestionAnswer.QASet q = questions[i];

            TextView tv = new TextView(this);
            String text = (i + 1) + ". " + q.question +
                    "\nYour Answer: " + userAnswers[i] +
                    (userAnswers[i].equals(q.correctAnswer) ? " ✅" : " ❌") +
                    "\nCorrect Answer: " + q.correctAnswer + "\n";

            tv.setText(text);
            tv.setTextSize(16);
            tv.setTextColor(getResources().getColor(android.R.color.black));
            tv.setPadding(10, 20, 10, 20);
            resultContainer.addView(tv);
        }


        uploadResultToFirebase(topic, score, total);
    }

    private void uploadResultToFirebase(String topic, int score, int total) {
        String resultId = FirebaseDatabase.getInstance().getReference("QuizResults").push().getKey();

        Map<String, Object> resultData = new HashMap<>();
        resultData.put("topic", topic);
        resultData.put("score", score);
        resultData.put("totalQuestions", total);
        resultData.put("timestamp", System.currentTimeMillis());

        FirebaseDatabase.getInstance()
                .getReference("QuizResults")
                .child(resultId)
                .setValue(resultData);
    }
}
