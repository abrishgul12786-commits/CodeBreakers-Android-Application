
package com.example.codebreakerproject;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class AchievementsActivity extends AppCompatActivity {

    private TextView tvXP;
    private TextView tvCompletedMissions;

    private TextView tvBadge1;
    private TextView tvBadge2;
    private TextView tvBadge3;

    private ProgressBar achievementProgress;
    private Button btnBack;

    private SharedPreferences preferences;

    private int totalXP;
    private int completedCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_achievements);

        preferences = getSharedPreferences(
                "PythonLearning",
                MODE_PRIVATE
        );

        connectViews();
        loadAchievements();

        btnBack.setOnClickListener(v -> finish());
    }

    private void connectViews() {

        tvXP = findViewById(R.id.tvAchievementXP);
        tvCompletedMissions = findViewById(R.id.tvCompletedMissions);

        tvBadge1 = findViewById(R.id.tvBadge1);
        tvBadge2 = findViewById(R.id.tvBadge2);
        tvBadge3 = findViewById(R.id.tvBadge3);

        achievementProgress = findViewById(R.id.achievementProgress);

        btnBack = findViewById(R.id.btnAchievementsBack);
    }

    private void loadAchievements() {

        totalXP = preferences.getInt("xp", 0);

        completedCount = 0;

        for (int i = 1; i <= 7; i++) {

            boolean completed = preferences.getBoolean(
                    "mission" + i + "Completed",
                    false
            );

            if (completed) {
                completedCount++;
            }
        }

        tvXP.setText(totalXP + " XP");

        tvCompletedMissions.setText(
                completedCount + " / 7"
        );

        achievementProgress.setProgress(completedCount);

        updateBadges();
    }

    private void updateBadges() {

        // First Hack Badge
        if (completedCount >= 1) {

            tvBadge1.setText("UNLOCKED");
            tvBadge1.setTextColor(
                    android.graphics.Color.parseColor("#00FF9C")
            );

        } else {

            tvBadge1.setText("LOCKED");
            tvBadge1.setTextColor(
                    android.graphics.Color.parseColor("#FF5555")
            );
        }

        // Code Explorer Badge
        if (completedCount >= 3) {

            tvBadge2.setText("UNLOCKED");
            tvBadge2.setTextColor(
                    android.graphics.Color.parseColor("#00FF9C")
            );

        } else {

            tvBadge2.setText("LOCKED");
            tvBadge2.setTextColor(
                    android.graphics.Color.parseColor("#FF5555")
            );
        }

        // Master Hacker Badge
        if (completedCount >= 7) {

            tvBadge3.setText("UNLOCKED");
            tvBadge3.setTextColor(
                    android.graphics.Color.parseColor("#00FF9C")
            );

        } else {

            tvBadge3.setText("LOCKED");
            tvBadge3.setTextColor(
                    android.graphics.Color.parseColor("#FF5555")
            );
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (preferences != null && tvXP != null) {
            loadAchievements();
        }
    }
}
