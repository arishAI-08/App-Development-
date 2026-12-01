package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.cardview.widget.CardView;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    private CardView cardTaskList, cardAddTask, cardReminders, cardCategories, cardProgress, cardProfile;
    private DrawerLayout drawerLayout;
    private Button btnOpenDrawer;
    private NavigationView navigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        cardTaskList = findViewById(R.id.cardTaskList);
        cardAddTask = findViewById(R.id.cardAddTask);
        cardReminders = findViewById(R.id.cardReminders);
        cardCategories = findViewById(R.id.cardCategories);
        cardProgress = findViewById(R.id.cardProgress);
        cardProfile = findViewById(R.id.cardProfile);
        drawerLayout = findViewById(R.id.drawerLayout);
        btnOpenDrawer = findViewById(R.id.btnOpenDrawer);
        navigationView = findViewById(R.id.navigationView);

        btnOpenDrawer.setOnClickListener(v -> drawerLayout.openDrawer(GravityCompat.START));

        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();
                drawerLayout.closeDrawers();
                if (id == R.id.nav_dashboard) {
                    return true;
                } else if (id == R.id.nav_tasks) {
                    startActivity(new Intent(MainActivity.this, TaskListActivity.class));
                    return true;
                } else if (id == R.id.nav_add_task) {
                    startActivity(new Intent(MainActivity.this, AddTaskActivity.class));
                    return true;
                } else if (id == R.id.nav_progress) {
                    startActivity(new Intent(MainActivity.this, ProgressActivity.class));
                    return true;
                } else if (id == R.id.nav_profile) {
                    startActivity(new Intent(MainActivity.this, ProfileActivity.class));
                    return true;
                } else if (id == R.id.nav_logout) {
                    finishAffinity();
                    return true;
                }
                return false;
            }
        });

        cardTaskList.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, TaskListActivity.class);
            startActivity(intent);
        });

        cardAddTask.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddTaskActivity.class);
            startActivity(intent);
        });

        cardReminders.setOnClickListener(v -> {
            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Task Reminders")
                    .setMessage("🔔 Active Notifications:\n\n• Mobile App Design Due Tomorrow\n• Database Setup Due in 3 Days\n\nNotifications are fully active and scheduled!")
                    .setIcon(android.R.drawable.ic_lock_idle_alarm)
                    .setPositiveButton("OK", null)
                    .show();
        });

        cardCategories.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CustomListActivity.class);
            startActivity(intent);
        });

        cardProgress.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ProgressActivity.class);
            startActivity(intent);
        });

        cardProfile.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
            startActivity(intent);
        });
    }
}
