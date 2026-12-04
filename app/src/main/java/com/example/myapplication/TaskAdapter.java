package com.example.myapplication;

import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.ActionMode;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private final List<TaskModel> taskList;

    public TaskAdapter(List<TaskModel> taskList) {
        this.taskList = taskList;
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        TaskModel task = taskList.get(position);
        holder.tvTaskTitle.setText(task.getTitle());
        holder.tvTaskDesc.setText(task.getDescription());
        holder.tvTaskCategory.setText(task.getCategory());
        holder.cbTaskCompleted.setChecked(task.isCompleted());

        holder.cbTaskCompleted.setOnCheckedChangeListener((buttonView, isChecked) -> task.setCompleted(isChecked));

        // 1. Contextual Action Mode (CAB) on Long-Press of task card
        holder.itemView.setOnLongClickListener(v -> {
            ActionMode.Callback actionModeCallback = new ActionMode.Callback() {
                @Override
                public boolean onCreateActionMode(ActionMode mode, Menu menu) {
                    mode.setTitle("Selected: " + task.getTitle());
                    mode.getMenuInflater().inflate(R.menu.menu_task_list, menu);
                    return true;
                }

                @Override
                public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
                    return false;
                }

                @Override
                public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
                    int id = item.getItemId();
                    if (id == R.id.menu_sort) {
                        Toast.makeText(v.getContext(), "Action Mode: Edit " + task.getTitle(), Toast.LENGTH_SHORT).show();
                        mode.finish();
                        return true;
                    } else if (id == R.id.menu_filter) {
                        int pos = holder.getAbsoluteAdapterPosition();
                        if (pos != RecyclerView.NO_POSITION) {
                            taskList.remove(pos);
                            notifyItemRemoved(pos);
                            Toast.makeText(v.getContext(), "Action Mode: Task Deleted", Toast.LENGTH_SHORT).show();
                        }
                        mode.finish();
                        return true;
                    }
                    return false;
                }

                @Override
                public void onDestroyActionMode(ActionMode mode) {}
            };

            if (v.getContext() instanceof AppCompatActivity) {
                ((AppCompatActivity) v.getContext()).startSupportActionMode(actionModeCallback);
            }
            return true;
        });

        // 2. Floating Context Menu via Context Button on card
        holder.btnContextMenu.setOnCreateContextMenuListener((menu, v, menuInfo) -> {
            menu.setHeaderTitle("Floating Context Menu");
            menu.add(0, 201, 0, "Context: Edit (" + task.getTitle() + ")");
            menu.add(0, 202, 1, "Context: Delete");
            menu.add(0, 203, 2, "Context: Mark Completed");
        });
        holder.btnContextMenu.setOnClickListener(v -> v.showContextMenu());

        // 3. Popup Menu on Edit Button click
        holder.btnEditTask.setOnClickListener(v -> {
            PopupMenu popupMenu = new PopupMenu(v.getContext(), v);
            popupMenu.getMenu().add("Task Details");
            popupMenu.getMenu().add("Edit Task");
            popupMenu.setOnMenuItemClickListener(menuItem -> {
                String menuTitle = menuItem.getTitle().toString();
                if ("Task Details".equals(menuTitle)) {
                    new AlertDialog.Builder(v.getContext())
                            .setTitle("Task: " + task.getTitle())
                            .setMessage("Description:\n" + task.getDescription() + "\n\nCategory: " + task.getCategory() + "\nStatus: " + (task.isCompleted() ? "Completed" : "Pending"))
                            .setIcon(android.R.drawable.ic_dialog_info)
                            .setPositiveButton("OK", null)
                            .show();
                } else if ("Edit Task".equals(menuTitle)) {
                    LinearLayout layout = new LinearLayout(v.getContext());
                    layout.setOrientation(LinearLayout.VERTICAL);
                    layout.setPadding(48, 32, 48, 32);

                    final EditText inputTitle = new EditText(v.getContext());
                    inputTitle.setText(task.getTitle());
                    inputTitle.setHint("Task Title");
                    layout.addView(inputTitle);

                    final EditText inputDesc = new EditText(v.getContext());
                    inputDesc.setText(task.getDescription());
                    inputDesc.setHint("Task Description");
                    layout.addView(inputDesc);

                    new AlertDialog.Builder(v.getContext())
                            .setTitle("Edit Task")
                            .setView(layout)
                            .setPositiveButton("Update", (dialog, which) -> {
                                task.setTitle(inputTitle.getText().toString().trim());
                                task.setDescription(inputDesc.getText().toString().trim());
                                notifyItemChanged(holder.getAbsoluteAdapterPosition());
                                Toast.makeText(v.getContext(), "Task Updated Successfully!", Toast.LENGTH_SHORT).show();
                            })
                            .setNegativeButton("Cancel", null)
                            .show();
                }
                return true;
            });
            popupMenu.show();
        });

        holder.btnDeleteTask.setOnClickListener(v -> {
            int pos = holder.getAbsoluteAdapterPosition();
            if (pos != RecyclerView.NO_POSITION) {
                taskList.remove(pos);
                notifyItemRemoved(pos);
                Toast.makeText(v.getContext(), "Task Deleted Successfully", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    public static class TaskViewHolder extends RecyclerView.ViewHolder {
        TextView tvTaskTitle, tvTaskDesc, tvTaskCategory;
        CheckBox cbTaskCompleted;
        Button btnContextMenu, btnEditTask, btnDeleteTask;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTaskTitle = itemView.findViewById(R.id.tvTaskTitle);
            tvTaskDesc = itemView.findViewById(R.id.tvTaskDesc);
            tvTaskCategory = itemView.findViewById(R.id.tvTaskCategory);
            cbTaskCompleted = itemView.findViewById(R.id.cbTaskCompleted);
            btnContextMenu = itemView.findViewById(R.id.btnContextMenu);
            btnEditTask = itemView.findViewById(R.id.btnEditTask);
            btnDeleteTask = itemView.findViewById(R.id.btnDeleteTask);
        }
    }
}
