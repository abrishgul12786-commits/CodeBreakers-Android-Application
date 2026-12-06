package com.example.codebreakerproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    TextView tvWelcome;
    TextView cardGame, cardProfile;
    TextView cardLearning, cardAchievements;

    Button btnLogout;

    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        tvWelcome = findViewById(R.id.tvWelcome);

        cardGame = findViewById(R.id.cardGame);
        cardProfile = findViewById(R.id.cardProfile);
        cardLearning = findViewById(R.id.cardLearning);
        cardAchievements = findViewById(R.id.cardAchievements);

        btnLogout = findViewById(R.id.btnLogout);

        preferences = getSharedPreferences(
                "CodeBreakersAuth",
                MODE_PRIVATE
        );

        String name = preferences.getString("name", "Hacker");
        tvWelcome.setText("Welcome, " + name + "!");

        // Open existing CodeBreakers game
        cardGame.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DashboardActivity.this,
                    MainActivity.class
            );

            startActivity(intent);
        });

        // Open Profile screen
        cardProfile.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DashboardActivity.this,
                    ProfileActivity.class
            );

            startActivity(intent);
        });

        // Open Python Learning mini-game
        cardLearning.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DashboardActivity.this,
                    LearningActivity.class
            );

            startActivity(intent);
        });

        // Open Achievements screen
        cardAchievements.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DashboardActivity.this,
                    AchievementsActivity.class
            );

            startActivity(intent);
        });

        // Logout
        btnLogout.setOnClickListener(v -> logoutUser());
    }

    private void logoutUser() {

        preferences.edit()
                .putBoolean("isLoggedIn", false)
                .apply();

        Intent intent = new Intent(
                DashboardActivity.this,
                LoginActivity.class
        );

        intent.setFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK |
                        Intent.FLAG_ACTIVITY_CLEAR_TASK
        );

        startActivity(intent);
        finish();
    }
}
