
package com.example.codebreakerproject;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LessonActivity extends AppCompatActivity {

    private TextView tvTitle, tvDescription, tvContent;
    private TextView tvCode, tvOutput, tvChallenge, tvFeedback;

    private RadioGroup rgAnswers;
    private RadioButton option1, option2, option3, option4;

    private Button btnHint, btnSubmit, btnNext, btnBack;

    private SharedPreferences preferences;

    private int missionNumber;
    private int correctOption;
    private boolean completed = false;

    private final String[] titles = {
            "PYTHON INITIATION",
            "VARIABLE EXTRACTION",
            "OPERATOR OVERRIDE",
            "LOGIC FIREWALL",
            "LOOP INFILTRATION",
            "DATA RECOVERY",
            "FUNCTION PROTOCOL"
    };

    private final String[] descriptions = {
            "Learn the basics of Python programming.",
            "Learn how to store information using variables.",
            "Explore operators used in Python.",
            "Learn how programs make decisions.",
            "Learn how to repeat instructions using loops.",
            "Learn how to store and organize collections of data.",
            "Learn how to create reusable blocks of code."
    };

    private final String[] lessons = {
            "Python is a high-level programming language. " +
                    "It is used to develop websites, applications, " +
                    "automation tools and much more.\n\n" +
                    "The print() function displays information on the screen. " +
                    "Text is written inside quotation marks.\n\n" +
                    "Comments begin with the # symbol.",

            "A variable stores information in a program. " +
                    "You can create a variable by giving it a name and a value.\n\n" +
                    "Python automatically identifies the data type.\n\n" +
                    "Common types include int, float, str and bool.",

            "Operators perform operations on values.\n\n" +
                    "Arithmetic operators include +, -, *, / and %.\n\n" +
                    "Comparison operators include ==, !=, > and <.\n\n" +
                    "Logical operators include and, or and not.",

            "Conditional statements help a program make decisions.\n\n" +
                    "The if statement checks a condition.\n\n" +
                    "else runs when the if condition is false.\n\n" +
                    "elif checks another condition.",

            "Loops repeat a block of code.\n\n" +
                    "A for loop is commonly used to iterate over a sequence.\n\n" +
                    "A while loop repeats while its condition is true.\n\n" +
                    "break stops a loop and continue skips to the next iteration.",

            "Collections store multiple values.\n\n" +
                    "A list is ordered and changeable.\n\n" +
                    "A tuple is ordered and unchangeable.\n\n" +
                    "A dictionary stores key-value pairs.\n\n" +
                    "A set stores unique values.",

            "Functions are reusable blocks of code.\n\n" +
                    "The def keyword is used to define a function.\n\n" +
                    "Parameters receive information, and return sends a result back."
    };

    private final String[] codeExamples = {
            "print(\"Hello, Hacker!\")",
            "player = \"Hacker\"\nprint(player)",
            "print(10 + 5)",
            "if 10 > 5:\n    print(\"Access Granted\")",
            "for i in range(3):\n    print(i)",
            "skills = [\"Python\", \"Java\"]\nprint(skills[0])",
            "def greet():\n    return \"Welcome\"\n\nprint(greet())"
    };

    private final String[] outputs = {
            "Hello, Hacker!",
            "Hacker",
            "15",
            "Access Granted",
            "0\n1\n2",
            "Python",
            "Welcome"
    };

    private final String[] questions = {
            "What will print(\"Hello, Hacker!\") display?",
            "Which value will be displayed by print(player)?",
            "What is the result of 10 + 5?",
            "Which message will the condition display?",
            "What numbers will range(3) generate?",
            "What is the value at index 0?",
            "What will the greet() function return?"
    };

    private final String[][] answers = {
            {"Hello, Hacker!", "Python", "Error", "Nothing"},
            {"Hacker", "player", "Error", "Python"},
            {"10", "15", "50", "5"},
            {"Access Granted", "Access Denied", "Error", "Nothing"},
            {"1, 2, 3", "0, 1, 2", "0, 1, 2, 3", "3"},
            {"Java", "Python", "skills", "Error"},
            {"Hello", "greet", "Welcome", "Nothing"}
    };

    private final int[] correctAnswers = {
            0, 0, 1, 0, 1, 1, 2
    };

    private final String[] hints = {
            "Hint: print() displays the text written inside quotation marks.",
            "Hint: The variable player contains the value Hacker.",
            "Hint: Add 10 and 5 together.",
            "Hint: 10 is greater than 5, so the if condition is true.",
            "Hint: range(3) starts at 0 and stops before 3.",
            "Hint: List indexing starts at 0.",
            "Hint: Look at the text written after the return keyword."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lesson);

        preferences = getSharedPreferences(
                "PythonLearning",
                MODE_PRIVATE
        );

        missionNumber = getIntent().getIntExtra(
                "missionNumber",
                1
        );

        if (missionNumber < 1 || missionNumber > 7) {
            missionNumber = 1;
        }

        connectViews();
        showMission();
        setupButtons();
    }

    private void connectViews() {

        tvTitle = findViewById(R.id.tvMissionTitle);
        tvDescription = findViewById(R.id.tvMissionDescription);
        tvContent = findViewById(R.id.tvLessonContent);
        tvCode = findViewById(R.id.tvCodeExample);
        tvOutput = findViewById(R.id.tvExpectedOutput);
        tvChallenge = findViewById(R.id.tvChallenge);
        tvFeedback = findViewById(R.id.tvFeedback);

        rgAnswers = findViewById(R.id.rgAnswers);

        option1 = findViewById(R.id.option1);
        option2 = findViewById(R.id.option2);
        option3 = findViewById(R.id.option3);
        option4 = findViewById(R.id.option4);

        btnHint = findViewById(R.id.btnHint);
        btnSubmit = findViewById(R.id.btnSubmitAnswer);
        btnNext = findViewById(R.id.btnNextMission);
        btnBack = findViewById(R.id.btnLessonBack);
    }

    private void showMission() {

        int index = missionNumber - 1;

        tvTitle.setText(
                "MISSION 0" + missionNumber + ": " + titles[index]
        );

        tvDescription.setText(descriptions[index]);
        tvContent.setText(lessons[index]);
        tvCode.setText(codeExamples[index]);
        tvOutput.setText(outputs[index]);
        tvChallenge.setText(questions[index]);

        option1.setText(answers[index][0]);
        option2.setText(answers[index][1]);
        option3.setText(answers[index][2]);
        option4.setText(answers[index][3]);

        rgAnswers.clearCheck();
        tvFeedback.setText("");

        completed = preferences.getBoolean(
                "mission" + missionNumber + "Completed",
                false
        );

        if (completed) {

            tvFeedback.setText(
                    "MISSION ALREADY COMPLETED! XP REWARDED."
            );

            tvFeedback.setTextColor(
                    Color.parseColor("#00FF9C")
            );

            btnSubmit.setEnabled(false);
            btnNext.setVisibility(View.VISIBLE);

        } else {

            btnSubmit.setEnabled(true);
            btnNext.setVisibility(View.GONE);
        }

        if (missionNumber == 7) {
            btnNext.setText("FINISH TRAINING");
        } else {
            btnNext.setText("BACK TO MISSIONS");
        }
    }

    private void setupButtons() {

        btnHint.setOnClickListener(v -> {

            String hint = hints[missionNumber - 1];

            Toast.makeText(
                    LessonActivity.this,
                    hint,
                    Toast.LENGTH_LONG
            ).show();
        });

        btnSubmit.setOnClickListener(v -> checkAnswer());

        btnNext.setOnClickListener(v -> {

            if (!completed) {
                return;
            }

            finish();
        });

        btnBack.setOnClickListener(v -> finish());
    }

    private void checkAnswer() {

        if (completed) {
            return;
        }

        int selectedId = rgAnswers.getCheckedRadioButtonId();

        if (selectedId == -1) {

            Toast.makeText(
                    this,
                    "Select an answer first!",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        int selectedOption;

        if (selectedId == R.id.option1) {
            selectedOption = 0;
        } else if (selectedId == R.id.option2) {
            selectedOption = 1;
        } else if (selectedId == R.id.option3) {
            selectedOption = 2;
        } else {
            selectedOption = 3;
        }

        correctOption = correctAnswers[missionNumber - 1];

        if (selectedOption == correctOption) {

            completed = true;

            int currentXP = preferences.getInt("xp", 0);
            int newXP = currentXP + 100;

            int unlocked = preferences.getInt(
                    "unlockedMission",
                    1
            );

            int nextUnlocked = Math.min(
                    7,
                    Math.max(unlocked, missionNumber + 1)
            );

            preferences.edit()
                    .putInt("xp", newXP)
                    .putInt("unlockedMission", nextUnlocked)
                    .putBoolean(
                            "mission" + missionNumber + "Completed",
                            true
                    )
                    .apply();

            tvFeedback.setText(
                    "✓ ACCESS GRANTED!\n\n" +
                            "Correct answer!\n" +
                            "+100 XP REWARDED"
            );

            tvFeedback.setTextColor(
                    Color.parseColor("#00FF9C")
            );

            btnSubmit.setEnabled(false);
            btnNext.setVisibility(View.VISIBLE);

            Toast.makeText(
                    this,
                    "Mission completed! +100 XP",
                    Toast.LENGTH_SHORT
            ).show();

        } else {

            tvFeedback.setText(
                    "✕ ACCESS DENIED!\n\n" +
                            "Incorrect answer. Try again or use a hint."
            );

            tvFeedback.setTextColor(
                    Color.parseColor("#FF5555")
            );
        }
    }
}
