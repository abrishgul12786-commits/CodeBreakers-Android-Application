
package com.example.codebreakerproject;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import android.app.AlertDialog;

import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    private Switch switchSound;
    private Switch switchNotifications;
    private Switch switchDarkMode;

    private LinearLayout settingsRoot;
    private TextView settingsTitle;
    private TextView settingsSubtitle;

    private SharedPreferences settingsPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        settingsPreferences = getSharedPreferences(
                "CodeBreakersSettings",
                MODE_PRIVATE
        );

        settingsRoot = findViewById(R.id.settingsRoot);
        settingsTitle = findViewById(R.id.settingsTitle);
        settingsSubtitle = findViewById(R.id.settingsSubtitle);

        switchSound = findViewById(R.id.switchSound);
        switchNotifications = findViewById(R.id.switchNotifications);
        switchDarkMode = findViewById(R.id.switchDarkMode);

        Button btnAbout = findViewById(R.id.btnAbout);
        Button btnResetProgress = findViewById(R.id.btnResetProgress);
        Button btnBack = findViewById(R.id.btnSettingsBack);

        // Load saved settings
        switchSound.setChecked(
                settingsPreferences.getBoolean("sound", true)
        );

        switchNotifications.setChecked(
                settingsPreferences.getBoolean("notifications", true)
        );

        switchDarkMode.setChecked(
                settingsPreferences.getBoolean("darkMode", true)
        );

        applyTheme();

        // Sound preference
        switchSound.setOnCheckedChangeListener((buttonView, isChecked) -> {
            settingsPreferences.edit()
                    .putBoolean("sound", isChecked)
                    .apply();
        });

        // Notification preference
        switchNotifications.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {
                    settingsPreferences.edit()
                            .putBoolean("notifications", isChecked)
                            .apply();
                }
        );

        // Dark mode preference
        switchDarkMode.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {
                    settingsPreferences.edit()
                            .putBoolean("darkMode", isChecked)
                            .apply();

                    applyTheme();
                }
        );

        // About button
        btnAbout.setOnClickListener(v -> showAboutDialog());

        // Reset progress button
        btnResetProgress.setOnClickListener(v -> confirmResetProgress());

        // Back button
        btnBack.setOnClickListener(v -> finish());
    }

    private void applyTheme() {

        boolean darkMode = settingsPreferences.getBoolean(
                "darkMode",
                true
        );

        if (darkMode) {

            settingsRoot.setBackgroundColor(0xFF080D1B);
            settingsTitle.setTextColor(0xFF00E5FF);
            settingsSubtitle.setTextColor(0xFFAAB3C5);

        } else {

            settingsRoot.setBackgroundColor(0xFFF1F5F9);
            settingsTitle.setTextColor(0xFF123456);
            settingsSubtitle.setTextColor(0xFF455A64);
        }
    }

    private void showAboutDialog() {

        new AlertDialog.Builder(this)
                .setTitle("ABOUT CODEBREAKERS")
                .setMessage(
                        "CODEBREAKERS - HACK THE SYSTEM\n\n" +
                                "Version 1.0\n\n" +
                                "A Python learning adventure game " +
                                "designed to help users learn programming " +
                                "through interactive missions and challenges.\n\n" +
                                "Keep learning. Keep hacking!"
                )
                .setPositiveButton("GOT IT", null)
                .show();
    }

    private void confirmResetProgress() {

        new AlertDialog.Builder(this)
                .setTitle("RESET GAME PROGRESS?")
                .setMessage(
                        "Are you sure you want to reset your XP, " +
                                "unlocked missions and completed missions?\n\n" +
                                "This action cannot be undone."
                )
                .setNegativeButton("CANCEL", null)
                .setPositiveButton("RESET", (dialog, which) -> {

                    SharedPreferences gamePreferences =
                            getSharedPreferences(
                                    "PythonLearning",
                                    MODE_PRIVATE
                            );

                    SharedPreferences.Editor editor =
                            gamePreferences.edit();

                    editor.putInt("xp", 0);
                    editor.putInt("unlockedMission", 1);

                    for (int i = 1; i <= 7; i++) {
                        editor.putBoolean(
                                "mission" + i + "Completed",
                                false
                        );
                    }

                    editor.apply();

                    Toast.makeText(
                            this,
                            "Game progress reset successfully!",
                            Toast.LENGTH_LONG
                    ).show();
                })
                .show();
    }
}
