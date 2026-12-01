package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;

public class AddTaskActivity extends AppCompatActivity {

    private TextInputEditText etTaskTitle, etTaskDesc;
    private Spinner spinnerCategory;
    private Button btnSaveTask;

    String[] categories = {"Study", "Work", "Personal", "Urgent"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        etTaskTitle = findViewById(R.id.etTaskTitle);
        etTaskDesc = findViewById(R.id.etTaskDesc);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        btnSaveTask = findViewById(R.id.btnSaveTask);

        // Default Spinner Adapter setup
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);

        btnSaveTask.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = etTaskTitle.getText() != null ? etTaskTitle.getText().toString().trim() : "";
                String desc = etTaskDesc.getText() != null ? etTaskDesc.getText().toString().trim() : "";
                String selectedCategory = spinnerCategory.getSelectedItem().toString();

                if (title.isEmpty()) {
                    Toast.makeText(AddTaskActivity.this, "Please enter task title", Toast.LENGTH_SHORT).show();
                } else {
                    // Dynamically add to the task list so it appears instantly in TaskListActivity
                    if (TaskListActivity.taskList == null) {
                        TaskListActivity.taskList = new ArrayList<>();
                    }
                    TaskListActivity.taskList.add(new TaskModel(title, desc, selectedCategory, false));

                    Toast.makeText(AddTaskActivity.this, "Task Saved & Added Dynamically!", Toast.LENGTH_SHORT).show();
                    finish();
                }
            }
        });
    }
}
