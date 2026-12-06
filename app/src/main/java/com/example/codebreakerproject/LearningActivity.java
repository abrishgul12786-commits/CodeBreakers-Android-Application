
package com.example.codebreakerproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LearningActivity extends AppCompatActivity {

    private TextView[] missions;
    private TextView xpText;
    private ProgressBar progressBar;
    private SharedPreferences preferences;

    private int xp;
    private int unlockedMission;

    private final String[] missionNames = {
            "PYTHON INITIATION",
            "VARIABLE EXTRACTION",
            "OPERATOR OVERRIDE",
            "LOGIC FIREWALL",
            "LOOP INFILTRATION",
            "DATA RECOVERY",
            "FUNCTION PROTOCOL"
    };

    private final String[] missionDescriptions = {
            "Learn what Python is and understand your first print() statement.",
            "Learn variables and how to store information.",
            "Understand arithmetic and comparison operators.",
            "Learn if, else and decision making.",
            "Understand for loops and while loops.",
            "Explore lists, tuples and dictionaries.",
            "Learn how to create and use functions."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_learning);

        preferences = getSharedPreferences("PythonLearning", MODE_PRIVATE);

        xp = preferences.getInt("xp", 0);
        unlockedMission = preferences.getInt("unlockedMission", 1);

        xpText = findViewById(R.id.tvLearningXP);
        progressBar = findViewById(R.id.learningProgress);

        missions = new TextView[]{
                findViewById(R.id.lesson1),
                findViewById(R.id.lesson2),
                findViewById(R.id.lesson3),
                findViewById(R.id.lesson4),
                findViewById(R.id.lesson5),
                findViewById(R.id.lesson6),
                findViewById(R.id.lesson7)
        };

        updateMissionScreen();

        for (int i = 0; i < missions.length; i++) {
            final int missionNumber = i + 1;

            missions[i].setOnClickListener(v -> {
                if (missionNumber <= unlockedMission) {
                    openMission(missionNumber);
                } else {
                    Toast.makeText(
                            this,
                            "Complete the previous mission first!",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            });
        }

        Button backButton = findViewById(R.id.btnLearningBack);

        backButton.setOnClickListener(v -> finish());
    }

    private void updateMissionScreen() {

        xpText.setText("TRAINING XP: " + xp);

        progressBar.setProgress((unlockedMission - 1) * 100 / 7);

        for (int i = 0; i < missions.length; i++) {

            if (i + 1 <= unlockedMission) {

                missions[i].setText(
                        "▶  MISSION 0" + (i + 1) +
                                "\n" + missionNames[i] +
                                "\n" + missionDescriptions[i]
                );

                missions[i].setTextColor(Color.parseColor("#00E5FF"));
                missions[i].setClickable(true);

            } else {

                missions[i].setText(
                        "🔒  MISSION 0" + (i + 1) +
                                "\n" + missionNames[i] +
                                "\nLOCKED SECURITY ZONE"
                );

                missions[i].setTextColor(Color.GRAY);
                missions[i].setClickable(true);
            }
        }
    }

    private void openMission(int missionNumber) {

        Intent intent = new Intent(
                LearningActivity.this,
                LessonActivity.class
        );

        intent.putExtra("missionNumber", missionNumber);
        intent.putExtra("missionName", missionNames[missionNumber - 1]);
        intent.putExtra("missionDescription",
                missionDescriptions[missionNumber - 1]);

        startActivity(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (preferences != null) {
            xp = preferences.getInt("xp", 0);
            unlockedMission = preferences.getInt("unlockedMission", 1);

            if (missions != null) {
                updateMissionScreen();
            }
        }
    }
}
