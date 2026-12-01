package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.ActionMode;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.List;

public class TaskListActivity extends AppCompatActivity {

    private RecyclerView recyclerViewTasks;
    private FloatingActionButton fabAddTask;
    private TabLayout tabLayout;
    private TaskAdapter taskAdapter;
    
    // Master task list and filtered display list
    public static List<TaskModel> taskList = new ArrayList<>();
    private final List<TaskModel> displayList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_list);

        // Setup Toolbar so Options Menu (3-vertical dots) appears
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        recyclerViewTasks = findViewById(R.id.recyclerViewTasks);
        fabAddTask = findViewById(R.id.fabAddTask);
        tabLayout = findViewById(R.id.tabLayout);

        if (taskList.isEmpty()) {
            taskList.add(new TaskModel("Mobile App Design", "Complete TaskTrack UI layouts and activities", "Study", true));
            taskList.add(new TaskModel("Database Setup", "Configure SQLite / Room for offline task storage", "Work", false));
            taskList.add(new TaskModel("Review Project Feasibility", "Prepare documentation for SZABIST-ISB MAD presentation", "Study", true));
            taskList.add(new TaskModel("Grocery Shopping", "Milk, Bread, Fruits and Vegetables", "Personal", false));
        }

        displayList.addAll(taskList);

        recyclerViewTasks.setLayoutManager(new LinearLayoutManager(this));
        taskAdapter = new TaskAdapter(displayList);
        recyclerViewTasks.setAdapter(taskAdapter);

        // Setup Tabs (Tab Navigation)
        tabLayout.addTab(tabLayout.newTab().setText("All Tasks"));
        tabLayout.addTab(tabLayout.newTab().setText("Pending"));
        tabLayout.addTab(tabLayout.newTab().setText("Completed"));

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                filterTasks(tab.getPosition());
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });

        // Register for Floating Context Menu
        registerForContextMenu(recyclerViewTasks);

        fabAddTask.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(TaskListActivity.this, AddTaskActivity.class);
                startActivity(intent);
            }
        });
    }

    private void filterTasks(int tabIndex) {
        displayList.clear();
        if (tabIndex == 0) {
            displayList.addAll(taskList);
        } else if (tabIndex == 1) {
            for (TaskModel task : taskList) {
                if (!task.isCompleted()) displayList.add(task);
            }
        } else if (tabIndex == 2) {
            for (TaskModel task : taskList) {
                if (task.isCompleted()) displayList.add(task);
            }
        }
        taskAdapter.notifyDataSetChanged();
    }

    @Override
    protected void onResume() {
        super.onResume();
        int currentTab = tabLayout.getSelectedTabPosition();
        filterTasks(Math.max(currentTab, 0));
    }

    // 1. Options Menu (Toolbar / Action Bar - 3 vertical dots)
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_task_list, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_sort) {
            Toast.makeText(this, "Option Selected: Sort Tasks", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.menu_filter) {
            Toast.makeText(this, "Option Selected: Filter Completed", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.menu_settings) {
            Toast.makeText(this, "Option Selected: Settings", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // 2. Floating Context Menu (Long-Press)
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.setHeaderTitle("Floating Context Menu");
        menu.add(0, 101, 0, "Edit Task");
        menu.add(0, 102, 1, "Delete Task");
        menu.add(0, 103, 2, "Mark as Completed");
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == 101) {
            Toast.makeText(this, "Floating Context Menu: Edit Task", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == 102) {
            Toast.makeText(this, "Floating Context Menu: Delete Task", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == 103) {
            Toast.makeText(this, "Floating Context Menu: Marked Completed", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onContextItemSelected(item);
    }
}
