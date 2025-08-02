package com.example.examapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

import java.util.ArrayList;
import java.util.Set;

public class Topic_Selection extends AppCompatActivity {

    Spinner topicSpinner;
    Button startQuizButton;
    ImageButton logoutButton;
    String selectedTopic = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_topic_selection);

        topicSpinner = findViewById(R.id.topicSpinner);
        startQuizButton = findViewById(R.id.startQuizButton);
        logoutButton = findViewById(R.id.logoutButton);


        logoutButton.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut(); // Sign out user
            Intent intent = new Intent(Topic_Selection.this, Login.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });


        Set<String> topicSet = QuestionAnswer.topics.keySet();
        ArrayList<String> topicList = new ArrayList<>();
        topicList.add("--Select--");
        topicList.addAll(topicSet);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                R.layout.custom_spinner_item,
                topicList
        );
        adapter.setDropDownViewResource(R.layout.custom_spinner_item);
        topicSpinner.setAdapter(adapter);

        topicSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                if (position == 0) {
                    selectedTopic = "";
                } else {
                    selectedTopic = topicList.get(position);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        startQuizButton.setOnClickListener(v -> {
            if (selectedTopic.isEmpty()) {
                Toast.makeText(Topic_Selection.this, "Please select a topic!", Toast.LENGTH_SHORT).show();
            } else {
                Intent intent = new Intent(Topic_Selection.this, MainActivity.class);
                intent.putExtra("selectedTopic", selectedTopic);
                startActivity(intent);
            }
        });
    }
}
