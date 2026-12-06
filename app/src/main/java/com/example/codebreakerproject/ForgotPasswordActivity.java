
package com.example.codebreakerproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ForgotPasswordActivity extends AppCompatActivity {

    EditText etRecoveryEmail;
    Button btnRecover;
    TextView tvBackToLogin;

    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        etRecoveryEmail = findViewById(R.id.etRecoveryEmail);
        btnRecover = findViewById(R.id.btnRecover);
        tvBackToLogin = findViewById(R.id.tvBackToLogin);

        preferences = getSharedPreferences(
                "CodeBreakersAuth", MODE_PRIVATE
        );

        btnRecover.setOnClickListener(v -> recoverPassword());

        tvBackToLogin.setOnClickListener(v -> finish());
    }

    private void recoverPassword() {

        String email = etRecoveryEmail.getText()
                .toString().trim();

        if (email.isEmpty()) {
            etRecoveryEmail.setError("Please enter your email");
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etRecoveryEmail.setError("Enter a valid email address");
            return;
        }

        String savedEmail = preferences.getString("email", "");

        if (email.equalsIgnoreCase(savedEmail)
                && !savedEmail.isEmpty()) {

            Intent intent = new Intent(
                    ForgotPasswordActivity.this,
                    ResetPasswordActivity.class
            );

            startActivity(intent);

        } else {
            Toast.makeText(this,
                    "No account found with this email",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
