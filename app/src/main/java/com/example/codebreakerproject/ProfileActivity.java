
package com.example.codebreakerproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    TextView tvProfileName, tvProfileEmail;
    Button btnProfileLogout, btnBackDashboard;

    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        tvProfileName = findViewById(R.id.tvProfileName);
        tvProfileEmail = findViewById(R.id.tvProfileEmail);

        btnProfileLogout = findViewById(R.id.btnProfileLogout);
        btnBackDashboard = findViewById(R.id.btnBackDashboard);

        preferences = getSharedPreferences(
                "CodeBreakersAuth", MODE_PRIVATE
        );

        // Display saved user information
        String name = preferences.getString("name", "Hacker");
        String email = preferences.getString("email", "Not available");

        tvProfileName.setText(name);
        tvProfileEmail.setText(email);

        btnProfileLogout.setOnClickListener(v -> logoutUser());

        btnBackDashboard.setOnClickListener(v -> finish());
    }

    private void logoutUser() {

        preferences.edit()
                .putBoolean("isLoggedIn", false)
                .apply();

        Intent intent = new Intent(
                ProfileActivity.this,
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
