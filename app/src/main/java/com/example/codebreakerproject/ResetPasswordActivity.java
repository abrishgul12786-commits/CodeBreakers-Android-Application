
package com.example.codebreakerproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ResetPasswordActivity extends AppCompatActivity {

    EditText etNewPassword, etConfirmNewPassword;
    Button btnResetPassword;

    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        etNewPassword = findViewById(R.id.etNewPassword);
        etConfirmNewPassword =
                findViewById(R.id.etConfirmNewPassword);

        btnResetPassword = findViewById(R.id.btnResetPassword);

        preferences = getSharedPreferences(
                "CodeBreakersAuth", MODE_PRIVATE
        );

        btnResetPassword.setOnClickListener(v -> resetPassword());
    }

    private void resetPassword() {

        String newPassword = etNewPassword.getText()
                .toString();

        String confirmPassword = etConfirmNewPassword.getText()
                .toString();

        if (newPassword.isEmpty() || confirmPassword.isEmpty()) {
            Toast.makeText(this,
                    "Please fill both fields",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (newPassword.length() < 6) {
            etNewPassword.setError(
                    "Password must be at least 6 characters"
            );
            return;
        }

        if (!newPassword.equals(confirmPassword)) {
            etConfirmNewPassword.setError(
                    "Passwords do not match"
            );
            return;
        }

        preferences.edit()
                .putString("password", newPassword)
                .putBoolean("isLoggedIn", false)
                .apply();

        Toast.makeText(this,
                "Password updated successfully! Please login.",
                Toast.LENGTH_LONG).show();

        Intent intent = new Intent(
                ResetPasswordActivity.this,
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
