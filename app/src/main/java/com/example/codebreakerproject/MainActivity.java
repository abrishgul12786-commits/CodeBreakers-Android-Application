
package com.example.codebreakerproject;

import android.os.Bundle;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private LinearLayout layout;
    private SharedPreferences preferences;

    private int completedLevels = 0;
    private int currentLevel = 1;
    private int bossQuestion = 0;
    private int xp = 0;

    private final int cyan = Color.rgb(0, 230, 255);
    private final int white = Color.WHITE;
    private final int dark = Color.rgb(10, 15, 30);
    private final int green = Color.rgb(0, 220, 130);
    private final int red = Color.rgb(255, 75, 90);
    private final int purple = Color.rgb(180, 100, 255);

    private final String[] levelNames = {
            "The First Door",
            "Firewall Logic",
            "Loop Override",
            "Data Extraction",
            "Final Encryption"
    };

    private final String[] levelDescriptions = {
            "Python Basics",
            "Conditions",
            "Loops",
            "Lists",
            "Functions and Final Challenge"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        preferences = getSharedPreferences("CodeBreakersProgress", MODE_PRIVATE);

        completedLevels = preferences.getInt("completedLevels", 0);
        xp = preferences.getInt("xp", completedLevels * 100);

        completedLevels = Math.max(0, Math.min(5, completedLevels));

        showHome();
    }

    // ---------------- COMMON UI METHODS ----------------



    private void setupLayout() {
        ScrollView scrollView = new ScrollView(this);
        scrollView.setFillViewport(true);
        scrollView.setBackgroundColor(dark);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER_HORIZONTAL);

        // Responsive spacing based on screen density
        float density = getResources().getDisplayMetrics().density;

        int sidePadding = (int) (24 * density);
        int topPadding = (int) (48 * density);
        int bottomPadding = (int) (28 * density);

        layout.setPadding(
                sidePadding,
                topPadding,
                sidePadding,
                bottomPadding
        );

        scrollView.addView(layout);
        setContentView(scrollView);
    }


    private void clearScreen() {
        setupLayout();
    }

    private void addText(String message, int size, int color) {
        TextView text = new TextView(this);
        text.setText(message);
        text.setTextColor(color);
        text.setTextSize(size);
        text.setGravity(Gravity.CENTER);
        text.setPadding(8, 12, 8, 12);
        text.setTypeface(null, Typeface.BOLD);

        layout.addView(text);
    }

    private void addButton(String title, Runnable action) {
        addButton(title, action, true);
    }

    private void addButton(String title, Runnable action, boolean enabled) {
        Button button = new Button(this);
        button.setText(title);
        button.setTextColor(white);
        button.setTextSize(15);
        button.setAllCaps(false);
        button.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(
                        enabled ? Color.rgb(20, 70, 100) : Color.DKGRAY
                )
        );

        button.setEnabled(enabled);
        button.setAlpha(enabled ? 1f : 0.5f);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(0, 9, 0, 9);
        button.setLayoutParams(params);

        button.setOnClickListener(v -> action.run());

        layout.addView(button);
    }

    private void saveProgress() {
        preferences.edit()
                .putInt("completedLevels", completedLevels)
                .putInt("xp", xp)
                .apply();
    }

    // ---------------- HOME SCREEN ----------------

    private void showHome() {
        clearScreen();

        addText("CODEBREAKERS", 32, cyan);
        addText("HACK THE SYSTEM", 20, purple);

        addText("Welcome, Hacker!", 23, white);
        addText("Your mission is to solve coding challenges.", 16, white);

        addText("Learn Python. Complete missions. Become a Cyber Legend.",
                15, cyan);

        addButton("START GAME", this::showMissions);
        addButton("EXIT GAME", this::finish);
    }

    // ---------------- MISSION CONTROL ----------------

    private void showMissions() {
        clearScreen();

        addText("MISSION CONTROL", 28, cyan);
        addText("Choose your mission", 18, white);

        addText("Completed Missions: " + completedLevels + "/5",
                18, green);

        addText("XP: " + xp, 18, purple);

        for (int i = 1; i <= 5; i++) {

            final int level = i;

            if (level <= completedLevels) {
                addButton("✓ LEVEL " + level + " - " +
                                levelNames[level - 1] + " (COMPLETED)",
                        () -> openLevel(level), true);

            } else if (level == completedLevels + 1) {
                addButton("🔓 LEVEL " + level + " - " +
                                levelNames[level - 1],
                        () -> openLevel(level), true);

            } else {
                addButton("🔒 LEVEL " + level + " - " +
                                levelNames[level - 1] + " (LOCKED)",
                        () -> Toast.makeText(this,
                                "Complete the previous mission first!",
                                Toast.LENGTH_SHORT).show(), false);
            }
        }

        // Show this message only after all five missions are completed.
        if (completedLevels == 5) {
            addText("ALL MISSIONS COMPLETED!", 22, purple);
            addText("Your journey is complete!", 17, white);

            addButton("VIEW VICTORY SCREEN", this::showVictory);
        }

        addButton("BACK TO HOME", this::showHome);
    }

    // ---------------- OPEN LEVEL ----------------

    private void openLevel(int level) {

        // Only the next incomplete level can be opened.
        if (level != completedLevels + 1) {
            Toast.makeText(this,
                    "Complete the previous mission first!",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (level < 1 || level > 5) {
            showMissions();
            return;
        }

        currentLevel = level;
        showLevelIntro(level);
    }

    // ---------------- LEVEL INTRODUCTION ----------------

    private void showLevelIntro(int level) {
        clearScreen();

        addText("MISSION " + level, 28, cyan);
        addText(levelNames[level - 1], 24, purple);
        addText(levelDescriptions[level - 1], 18, white);

        addText("Complete this challenge to unlock the next mission.",
                16, white);

        addButton("START MISSION", () -> {

            if (level != completedLevels + 1) {
                showMissions();
                return;
            }

            if (level == 1) {
                startLevelOne();
            } else if (level == 2) {
                startQuestion(2);
            } else if (level == 3) {
                startQuestion(3);
            } else if (level == 4) {
                startQuestion(4);
            } else if (level == 5) {
                bossQuestion = 0;
                showBossQuestion();
            }
        });

        addButton("BACK TO MISSIONS", this::showMissions);
    }

    // ---------------- LEVEL 1: PYTHON BASICS ----------------

    private void startLevelOne() {

        String[][] questions = {
                {"Which keyword is used to display output in Python?",
                        "input()", "print()", "display()", "show()", "B",
                        "The print() function displays output."},

                {"Which symbol is used for comments in Python?",
                        "//", "/*", "#", "--", "C",
                        "Python uses # for single-line comments."},

                {"Which data type stores whole numbers?",
                        "int", "str", "float", "bool", "A",
                        "The int data type stores whole numbers."},

                {"Which function gets input from the user?",
                        "print()", "input()", "read()", "scan()", "B",
                        "The input() function takes user input."},

                {"Which symbol is used for multiplication?",
                        "+", "-", "*", "/", "C",
                        "The * operator performs multiplication."},

                {"Which value represents True in Python?",
                        "true", "TRUE", "True", "1True", "C",
                        "Python uses True with a capital T."},

                {"Which data type stores text?",
                        "int", "str", "bool", "float", "B",
                        "The str data type stores text."},

                {"Which operator checks equality?",
                        "=", "==", "!=", "+=", "B",
                        "The == operator compares two values."},

                {"Which function finds the length of a string?",
                        "count()", "size()", "len()", "length()", "C",
                        "The len() function returns the length."},

                {"How do you create a variable in Python?",
                        "int x = 5", "x = 5", "var x = 5", "create x = 5", "B",
                        "Python variables are created using assignment."}
        };

        int index = new Random().nextInt(questions.length);
        String[] q = questions[index];

        showSingleQuestion(
                1,
                q[0],
                q[1],
                q[2],
                q[3],
                q[4],
                q[5],
                q[6]
        );
    }

    // ---------------- LEVELS 2, 3 AND 4 ----------------

    private void startQuestion(int level) {

        if (level != completedLevels + 1 ||
                level < 2 || level > 4) {
            showMissions();
            return;
        }

        currentLevel = level;

        if (level == 2) {
            showSingleQuestion(
                    2,
                    "What will this code print?\n\nx = 10\nif x > 5:\n    print('Yes')",
                    "No",
                    "Yes",
                    "10",
                    "Error",
                    "B",
                    "The condition x > 5 is true, so Yes is printed."
            );
        }

        else if (level == 3) {
            showSingleQuestion(
                    3,
                    "What is the output?\n\nfor i in range(3):\n    print(i)",
                    "1 2 3",
                    "0 1 2",
                    "0 1 2 3",
                    "3 2 1",
                    "B",
                    "range(3) produces 0, 1 and 2."
            );
        }

        else if (level == 4) {
            showSingleQuestion(
                    4,
                    "What is the output?\n\ndata = [10, 20, 30]\nprint(data[1])",
                    "10",
                    "20",
                    "30",
                    "Error",
                    "B",
                    "List indexing starts at 0, so data[1] is 20."
            );
        }
    }

    // ---------------- DISPLAY QUESTION ----------------

    private void showSingleQuestion(
            int level,
            String question,
            String optionA,
            String optionB,
            String optionC,
            String optionD,
            String answer,
            String explanation) {

        clearScreen();

        addText("LEVEL " + level, 25, cyan);
        addText(levelNames[level - 1], 21, purple);
        addText(question, 18, white);

        addButton("A. " + optionA,
                () -> checkAnswer(level, "A", answer, explanation));

        addButton("B. " + optionB,
                () -> checkAnswer(level, "B", answer, explanation));

        addButton("C. " + optionC,
                () -> checkAnswer(level, "C", answer, explanation));

        addButton("D. " + optionD,
                () -> checkAnswer(level, "D", answer, explanation));

        addButton("BACK TO MISSIONS", this::showMissions);
    }

    // ---------------- CHECK ANSWER ----------------

    private void checkAnswer(
            int level,
            String selected,
            String correct,
            String explanation) {

        if (level != completedLevels + 1) {
            showMissions();
            return;
        }

        clearScreen();

        if (selected.equals(correct)) {

            addText("ACCESS GRANTED!", 27, green);
            addText("Correct Answer!", 21, white);
            addText(explanation, 17, cyan);

            addButton("CONTINUE", () -> completeLevel(level));

        } else {

            addText("ACCESS DENIED!", 27, red);
            addText("Incorrect Answer!", 20, white);
            addText("Correct Answer: " + correct, 18, green);
            addText(explanation, 17, cyan);

            addButton("TRY AGAIN", () -> {
                if (level == 1) {
                    startLevelOne();
                } else {
                    startQuestion(level);
                }
            });
        }
    }

    // ---------------- COMPLETE LEVEL ----------------

    private void completeLevel(int level) {

        if (level != completedLevels + 1) {
            showMissions();
            return;
        }

        completedLevels++;
        xp += 100;

        saveProgress();

        if (completedLevels == 5) {
            bossQuestion = 0;
            startVictorySequence();
        } else {
            clearScreen();

            addText("MISSION COMPLETED!", 27, green);
            addText("+100 XP", 24, cyan);
            addText("Total XP: " + xp, 18, white);

            addText("Next mission unlocked!", 19, purple);

            addButton("CONTINUE", this::showMissions);
        }
    }

    // ---------------- FINAL BOSS ----------------

    private void showBossQuestion() {

        if (completedLevels != 4) {
            showMissions();
            return;
        }

        if (bossQuestion < 0 || bossQuestion >= 3) {
            showMissions();
            return;
        }

        clearScreen();

        addText("FINAL ENCRYPTION", 27, cyan);
        addText("FINAL BOSS CHALLENGE", 21, purple);
        addText("Question " + (bossQuestion + 1) + " of 3",
                18, white);

        String[] questions = {
                "What will this code return?\n\ndef secret():\n    return 'Unlocked'\n\nprint(secret())",

                "What is the output?\n\nkey = 'CYBER'\nprint(key[0])",

                "What is the output?\n\nfor i in range(1, 4):\n    print(i * 2)"
        };

        String[][] options = {
                {"A. secret", "B. Error", "C. Unlocked", "D. None"},
                {"A. Y", "B. C", "C. CYBER", "D. Error"},
                {"A. 1 2 3", "B. 2 4 6", "C. 2 3 4", "D. 1 4 9"}
        };

        String[] answers = {"C", "B", "B"};

        String[] explanations = {
                "The function returns the string Unlocked.",
                "String indexing starts at zero, so key[0] is C.",
                "The loop multiplies 1, 2 and 3 by 2."
        };

        addText(questions[bossQuestion], 17, white);

        for (int i = 0; i < 4; i++) {

            final String selected = String.valueOf((char) ('A' + i));

            addButton(options[bossQuestion][i],
                    () -> checkBossAnswer(
                            selected,
                            answers[bossQuestion],
                            explanations[bossQuestion]
                    ));
        }

        addButton("BACK TO MISSIONS", this::showMissions);
    }

    private void checkBossAnswer(
            String selected,
            String correct,
            String explanation) {

        if (completedLevels != 4 || bossQuestion < 0 ||
                bossQuestion >= 3) {
            showMissions();
            return;
        }

        clearScreen();

        if (selected.equals(correct)) {

            addText("ACCESS GRANTED!", 27, green);
            addText("Correct Answer!", 21, white);
            addText(explanation, 17, cyan);

            addButton("NEXT CHALLENGE", () -> {

                bossQuestion++;

                if (bossQuestion < 3) {
                    showBossQuestion();
                } else {
                    completeLevel(5);
                }
            });

        } else {

            addText("ACCESS DENIED!", 27, red);
            addText("Incorrect Answer!", 20, white);
            addText("Correct Answer: " + correct, 18, green);
            addText(explanation, 17, cyan);

            addButton("TRY AGAIN", this::showBossQuestion);
        }
    }

    // ---------------- VICTORY ANIMATION SEQUENCE ----------------

    private void startVictorySequence() {

        if (completedLevels != 5) {
            showMissions();
            return;
        }

        clearScreen();

        addText("SYSTEM BREACHED", 30, green);
        addText("All security levels defeated!", 19, cyan);

        addButton("CLAIM VICTORY", this::showVictory);
    }

    // ---------------- VICTORY SCREEN ----------------

    private void showVictory() {

        if (completedLevels != 5) {
            Toast.makeText(this,
                    "Complete all five missions first!",
                    Toast.LENGTH_SHORT).show();

            showMissions();
            return;
        }

        clearScreen();

        addText("CONGRATULATIONS!", 29, green);
        addText("CYBER LEGEND", 32, cyan);

        addText("You have successfully completed all five missions!",
                18, white);

        addText("ALL MISSIONS COMPLETED!", 22, purple);
        addText("Total XP: " + xp, 22, green);

        addText("ACHIEVEMENT UNLOCKED", 19, cyan);
        addText("🏆 CYBER LEGEND 🏆", 24, purple);

        addButton("PLAY AGAIN - RESTART JOURNEY",
                this::restartGame);

        addButton("BACK TO HOME", this::showHome);
    }

    // ---------------- RESTART GAME ----------------

    private void restartGame() {

        completedLevels = 0;
        xp = 0;
        bossQuestion = 0;

        preferences.edit()
                .clear()
                .apply();

        showHome();

        Toast.makeText(this,
                "New journey started!",
                Toast.LENGTH_SHORT).show();
    }
}
