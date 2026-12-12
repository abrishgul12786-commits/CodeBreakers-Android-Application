
package com.example.codebreakerproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText etEmail, etPassword;
    Button btnLogin;
    TextView tvForgot, tvRegister;
    CheckBox cbRememberMe;

    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvForgot = findViewById(R.id.tvForgot);
        tvRegister = findViewById(R.id.tvRegister);
        cbRememberMe = findViewById(R.id.cbRememberMe);

        preferences = getSharedPreferences(
                "CodeBreakersAuth", MODE_PRIVATE
        );

        // Load previously remembered email
        String rememberedEmail = preferences.getString(
                "rememberedEmail", ""
        );

        etEmail.setText(rememberedEmail);

        // Restore checkbox state
        cbRememberMe.setChecked(!rememberedEmail.isEmpty());

        btnLogin.setOnClickListener(v -> loginUser());

        tvRegister.setOnClickListener(v -> {
            Intent intent = new Intent(
                    LoginActivity.this,
                    RegisterActivity.class
            );
            startActivity(intent);
        });

        tvForgot.setOnClickListener(v -> {
            Intent intent = new Intent(
                    LoginActivity.this,
                    ForgotPasswordActivity.class
            );
            startActivity(intent);
        });
    }

    private void loginUser() {

        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this,
                    "Please enter email and password",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        String savedEmail = preferences.getString("email", "");
        String savedPassword = preferences.getString("password", "");

        if (email.equals(savedEmail) &&
                password.equals(savedPassword) &&
                !savedEmail.isEmpty()) {

            // Save or remove remembered email
            SharedPreferences.Editor editor = preferences.edit();

            if (cbRememberMe.isChecked()) {
                editor.putString("rememberedEmail", email);
            } else {
                editor.remove("rememberedEmail");
            }

            editor.putBoolean("isLoggedIn", true);
            editor.apply();

            Toast.makeText(this,
                    "Login successful!",
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(
                    LoginActivity.this,
                    DashboardActivity.class
            );

            startActivity(intent);
            finish();

        } else {

            Toast.makeText(this,
                    "Invalid email or password. Please register first.",
                    Toast.LENGTH_LONG).show();
        }
    }
}
