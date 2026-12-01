package com.example.myapplication;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProgressActivity extends AppCompatActivity {

    private GridView gridViewProgress;
    private TextView tvCompletedTasks, tvPendingTasks, tvPercentage;
    private ProgressBar progressBarWeekly;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress);

        gridViewProgress = findViewById(R.id.gridViewProgress);
        tvCompletedTasks = findViewById(R.id.tvCompletedTasks);
        tvPendingTasks = findViewById(R.id.tvPendingTasks);
        progressBarWeekly = findViewById(R.id.progressBarWeekly);
        tvPercentage = findViewById(R.id.tvPercentage);

        int completedCount = 0;
        int pendingCount = 0;
        int studyCount = 0, workCount = 0, personalCount = 0, urgentCount = 0;

        if (TaskListActivity.taskList != null) {
            for (TaskModel task : TaskListActivity.taskList) {
                if (task.isCompleted()) {
                    completedCount++;
                } else {
                    pendingCount++;
                }

                String cat = task.getCategory();
                if (cat != null) {
                    if (cat.equalsIgnoreCase("Study")) studyCount++;
                    else if (cat.equalsIgnoreCase("Work")) workCount++;
                    else if (cat.equalsIgnoreCase("Personal")) personalCount++;
                    else if (cat.equalsIgnoreCase("Urgent")) urgentCount++;
                }
            }
        }

        int totalTasks = completedCount + pendingCount;
        int percentage = totalTasks > 0 ? (completedCount * 100) / totalTasks : 0;

        tvCompletedTasks.setText("Completed Tasks: " + completedCount);
        tvPendingTasks.setText("Pending Tasks: " + pendingCount);
        progressBarWeekly.setProgress(percentage);
        tvPercentage.setText(percentage + "% Completed");

        String[] dynamicStats = {
                "Work Tasks: " + workCount,
                "Study Tasks: " + studyCount,
                "Personal Tasks: " + personalCount,
                "Urgent Tasks: " + urgentCount
        };

        ArrayAdapter<String> gridAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                dynamicStats
        );
        gridViewProgress.setAdapter(gridAdapter);

        gridViewProgress.setOnItemClickListener((parent, view, position, id) -> {
            String selected = dynamicStats[position];
            Toast.makeText(ProgressActivity.this, "Grid Category: " + selected, Toast.LENGTH_SHORT).show();
        });
    }
}
