
package com.example.codebreakerproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;

public class LearningActivity extends AppCompatActivity {

    // Tab Navigation
    private TabLayout learningTabs;
    private FrameLayout tabContainer;

    // Existing views
    private TextView xpText;
    private ProgressBar progressBar;
    private ListView missionListView;

    // Navigation Drawer
    private DrawerLayout learningDrawer;
    private NavigationView navigationView;
    private ImageButton btnOpenDrawer;

    // Progress tab views
    private View progressTab;
    private TextView tvProgressXP;
    private TextView tvProgressMissions;
    private ProgressBar progressTabBar;

    // Achievements tab views
    private View achievementsTab;
    private TextView tvAchievementCount;
    private TextView tvAchievementMessage;

    // Shared Preferences
    private SharedPreferences preferences;

    // Player progress
    private int xp;
    private int unlockedMission;

    // Mission data
    private ArrayList<Mission> missions;
    private MissionAdapter adapter;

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
            "Learn Python basics, print statements and syntax.",
            "Learn variables, data types and type conversion.",
            "Understand arithmetic and comparison operators.",
            "Learn if, else, elif and decision making.",
            "Understand for loops, while loops and range.",
            "Explore lists, tuples, dictionaries and sets.",
            "Learn functions, parameters and return values."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_learning);

        // Shared Preferences
        preferences = getSharedPreferences(
                "PythonLearning",
                MODE_PRIVATE
        );

        xp = preferences.getInt("xp", 0);
        unlockedMission = preferences.getInt("unlockedMission", 1);

        // Connect existing XML views
        xpText = findViewById(R.id.tvLearningXP);
        progressBar = findViewById(R.id.learningProgress);
        missionListView = findViewById(R.id.missionList);

        // Connect tab views
        learningTabs = findViewById(R.id.learningTabs);
        tabContainer = findViewById(R.id.tabContainer);

        progressTab = findViewById(R.id.progressTab);
        tvProgressXP = findViewById(R.id.tvProgressXP);
        tvProgressMissions = findViewById(R.id.tvProgressMissions);
        progressTabBar = findViewById(R.id.progressTabBar);

        achievementsTab = findViewById(R.id.achievementsTab);
        tvAchievementCount = findViewById(R.id.tvAchievementCount);
        tvAchievementMessage = findViewById(R.id.tvAchievementMessage);

        // Setup Navigation Drawer ONCE
        setupNavigationDrawer();

        // Create missions
        createMissionList();
        setupAdapter();

        // Back button
        Button backButton = findViewById(R.id.btnLearningBack);
        backButton.setOnClickListener(v -> finish());

        // Setup tabs
        setupTabs();

        // Initial screen
        updateMissionScreen();
        showSelectedTab(0);
    }

    // ==============================
    // NAVIGATION DRAWER
    // ==============================

    private void setupNavigationDrawer() {

        learningDrawer = findViewById(R.id.learningDrawer);
        navigationView = findViewById(R.id.navigationView);
        btnOpenDrawer = findViewById(R.id.btnOpenDrawer);


        if (learningDrawer == null ||
                navigationView == null ||
                btnOpenDrawer == null) {

            Toast.makeText(
                    this,
                    "Navigation Drawer views not found. Check XML IDs.",
                    Toast.LENGTH_LONG
            ).show();

            return;
        }

        learningDrawer.setDrawerLockMode(
                DrawerLayout.LOCK_MODE_UNLOCKED
        );

        // Three-line button
        btnOpenDrawer.setClickable(true);
        btnOpenDrawer.setFocusable(true);


        // Navigation menu selections
        navigationView.setNavigationItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_home) {

                Toast.makeText(
                        LearningActivity.this,
                        "You are already on the Learning screen",
                        Toast.LENGTH_SHORT
                ).show();

            } else if (id == R.id.nav_profile) {

                Intent intent = new Intent(
                        LearningActivity.this,
                        ProfileActivity.class
                );

                startActivity(intent);

            } else if (id == R.id.nav_settings) {

                Intent intent = new Intent(
                        LearningActivity.this,
                        SettingsActivity.class
                );

                startActivity(intent);
            } else if (id == R.id.nav_logout) {

                getSharedPreferences(
                        "CodeBreakersAuth",
                        MODE_PRIVATE
                ).edit()
                        .putBoolean("isLoggedIn", false)
                        .apply();

                Intent intent = new Intent(
                        LearningActivity.this,
                        LoginActivity.class
                );

                intent.setFlags(
                        Intent.FLAG_ACTIVITY_NEW_TASK |
                                Intent.FLAG_ACTIVITY_CLEAR_TASK
                );

                startActivity(intent);
                finish();
            }

            learningDrawer.closeDrawers();
            return true;
        });
    }

    // ==============================
    // TAB NAVIGATION
    // ==============================

    private void setupTabs() {

        learningTabs.addTab(
                learningTabs.newTab().setText("MISSIONS")
        );

        learningTabs.addTab(
                learningTabs.newTab().setText("PROGRESS")
        );

        learningTabs.addTab(
                learningTabs.newTab().setText("ACHIEVEMENTS")
        );

        learningTabs.addOnTabSelectedListener(
                new TabLayout.OnTabSelectedListener() {

                    @Override
                    public void onTabSelected(TabLayout.Tab tab) {
                        showSelectedTab(tab.getPosition());
                    }

                    @Override
                    public void onTabUnselected(TabLayout.Tab tab) {
                    }

                    @Override
                    public void onTabReselected(TabLayout.Tab tab) {
                        showSelectedTab(tab.getPosition());
                    }
                }
        );
    }

    // DISPLAY SELECTED TAB
    private void showSelectedTab(int position) {

        missionListView.setVisibility(View.GONE);
        progressTab.setVisibility(View.GONE);
        achievementsTab.setVisibility(View.GONE);

        if (position == 0) {

            missionListView.setVisibility(View.VISIBLE);

        } else if (position == 1) {

            progressTab.setVisibility(View.VISIBLE);
            updateProgressTab();

        } else if (position == 2) {

            achievementsTab.setVisibility(View.VISIBLE);
            updateAchievementsTab();
        }
    }

    // ==============================
    // PROGRESS TAB
    // ==============================

    private void updateProgressTab() {

        int completed = getCompletedMissionCount();

        int percentage = (completed * 100) / missions.size();

        tvProgressXP.setText("TOTAL XP: " + xp);

        tvProgressMissions.setText(
                "MISSIONS COMPLETED: " + completed + " / " + missions.size()
        );

        progressTabBar.setProgress(percentage);
    }

    // ==============================
    // ACHIEVEMENTS TAB
    // ==============================

    private void updateAchievementsTab() {

        int completed = getCompletedMissionCount();

        tvAchievementCount.setText(
                completed + " / " + missions.size() + " MISSIONS COMPLETED"
        );

        if (completed == 7) {

            tvAchievementMessage.setText(
                    "SYSTEM MASTER!\n\n" +
                            "All seven missions completed.\n" +
                            "Congratulations, Hacker!"
            );

        } else if (completed >= 3) {

            tvAchievementMessage.setText(
                    "RISING HACKER!\n\n" +
                            "You have completed three or more missions.\n" +
                            "Keep going!"
            );

        } else if (completed >= 1) {

            tvAchievementMessage.setText(
                    "FIRST STEP COMPLETE!\n\n" +
                            "You have completed your first mission.\n" +
                            "Continue your training!"
            );

        } else {

            tvAchievementMessage.setText(
                    "NO ACHIEVEMENTS YET.\n\n" +
                            "Complete your first mission to get started!"
            );
        }
    }

    // COUNT COMPLETED MISSIONS
    private int getCompletedMissionCount() {

        int completed = 0;

        for (Mission mission : missions) {
            if (mission.isCompleted()) {
                completed++;
            }
        }

        return completed;
    }

    // ==============================
    // CREATE MISSION LIST
    // ==============================

    private void createMissionList() {

        missions = new ArrayList<>();

        for (int i = 0; i < missionNames.length; i++) {

            int missionNumber = i + 1;

            boolean unlocked = missionNumber <= unlockedMission;

            boolean completed = preferences.getBoolean(
                    "mission" + missionNumber + "Completed",
                    false
            );

            Mission mission = new Mission(
                    missionNumber,
                    missionNames[i],
                    missionDescriptions[i],
                    100,
                    unlocked,
                    completed
            );

            missions.add(mission);
        }
    }

    // ==============================
    // CUSTOM ADAPTER
    // ==============================

    private void setupAdapter() {

        adapter = new MissionAdapter(this, missions);

        missionListView.setAdapter(adapter);

        // Register Context Menu
        registerForContextMenu(missionListView);

        // Mission click listener
        missionListView.setOnItemClickListener(
                (parent, view, position, id) -> {

                    Mission selectedMission = missions.get(position);

                    if (selectedMission.isUnlocked()) {

                        openMission(
                                selectedMission.getMissionNumber()
                        );

                    } else {

                        Toast.makeText(
                                this,
                                "Complete the previous mission first!",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                }
        );
    }

    // ==============================
    // UPDATE PLAYER PROGRESS
    // ==============================

    private void updateMissionScreen() {

        xp = preferences.getInt("xp", 0);

        unlockedMission = preferences.getInt(
                "unlockedMission",
                1
        );

        xpText.setText("TRAINING XP: " + xp);

        progressBar.setProgress(
                (unlockedMission - 1) * 100 / 7
        );

        for (Mission mission : missions) {

            int number = mission.getMissionNumber();

            mission.setUnlocked(number <= unlockedMission);

            mission.setCompleted(
                    preferences.getBoolean(
                            "mission" + number + "Completed",
                            false
                    )
            );
        }

        adapter.notifyDataSetChanged();
    }

    // ==============================
    // OPEN SELECTED MISSION
    // ==============================

    private void openMission(int missionNumber) {

        Intent intent = new Intent(
                LearningActivity.this,
                LessonActivity.class
        );

        intent.putExtra("missionNumber", missionNumber);

        intent.putExtra(
                "missionName",
                missionNames[missionNumber - 1]
        );

        intent.putExtra(
                "missionDescription",
                missionDescriptions[missionNumber - 1]
        );

        startActivity(intent);
    }

    // ==============================
    // REFRESH WHEN RETURNING
    // ==============================

    @Override
    protected void onResume() {
        super.onResume();

        if (preferences != null && missions != null) {

            updateMissionScreen();

            if (learningTabs != null &&
                    learningTabs.getSelectedTabPosition() != -1) {

                showSelectedTab(
                        learningTabs.getSelectedTabPosition()
                );
            }
        }
    }

    // ==============================
    // OPTIONS MENU
    // ==============================

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(
                R.menu.learning_menu,
                menu
        );

        return true;
    }

    // OPTIONS MENU ITEM SELECTION
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menuProfile) {

            Intent intent = new Intent(
                    LearningActivity.this,
                    ProfileActivity.class
            );

            startActivity(intent);
            return true;

        } else if (id == R.id.menuSettings) {

            Toast.makeText(
                    this,
                    "Settings module coming soon!",
                    Toast.LENGTH_SHORT
            ).show();

            return true;

        } else if (id == R.id.menuLogout) {

            SharedPreferences authPreferences =
                    getSharedPreferences(
                            "CodeBreakersAuth",
                            MODE_PRIVATE
                    );

            authPreferences.edit()
                    .putBoolean("isLoggedIn", false)
                    .apply();

            Intent intent = new Intent(
                    LearningActivity.this,
                    LoginActivity.class
            );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);
            finish();

            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // ==============================
    // CONTEXT MENU
    // ==============================

    @Override
    public void onCreateContextMenu(
            ContextMenu menu,
            View v,
            ContextMenu.ContextMenuInfo menuInfo
    ) {

        super.onCreateContextMenu(menu, v, menuInfo);

        menu.setHeaderTitle("Mission Options");

        menu.add(0, 1, 0, "View Mission Details");
        menu.add(0, 2, 1, "View Mission Status");
        menu.add(0, 3, 2, "Open Mission");
    }

    // CONTEXT MENU ITEM SELECTION
    @Override
    public boolean onContextItemSelected(MenuItem item) {

        AdapterView.AdapterContextMenuInfo info =
                (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();

        if (info == null) {
            return super.onContextItemSelected(item);
        }

        Mission mission = missions.get(info.position);

        int id = item.getItemId();

        if (id == 1) {

            Toast.makeText(
                    this,
                    mission.getMissionDescription(),
                    Toast.LENGTH_LONG
            ).show();

            return true;

        } else if (id == 2) {

            String status;

            if (mission.isCompleted()) {
                status = "COMPLETED";
            } else if (mission.isUnlocked()) {
                status = "UNLOCKED";
            } else {
                status = "LOCKED";
            }

            Toast.makeText(
                    this,
                    "Mission Status: " + status,
                    Toast.LENGTH_SHORT
            ).show();

            return true;

        } else if (id == 3) {

            if (mission.isUnlocked()) {

                openMission(mission.getMissionNumber());

            } else {

                Toast.makeText(
                        this,
                        "Complete the previous mission first!",
                        Toast.LENGTH_SHORT
                ).show();
            }

            return true;
        }

        return super.onContextItemSelected(item);
    }
    public void openLearningDrawer(View view) {

        DrawerLayout drawer = findViewById(R.id.learningDrawer);

        if (drawer != null) {
            drawer.openDrawer(Gravity.START);
        }
    }
}
