package com.todolist;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements TaskAdapter.TaskActionListener {
    
    private TaskDAO taskDAO;
    private TaskAdapter taskAdapter;
    private List<Task> currentTasks;
    
    // Views
    private EditText etTitle, etDescription;
    private Spinner spinnerPriority;
    private Button btnAddTask, btnShowAll, btnShowPending, btnShowCompleted;
    private ListView listViewTasks;
    private TextView tvTaskCount, tvEmptyMessage;
    
    // Estado atual do filtro
    private FilterType currentFilter = FilterType.ALL;
    private Task editingTask = null; // Tarefa sendo editada
    
    enum FilterType {
        ALL, PENDING, COMPLETED
    }
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        initializeViews();
        initializeDatabase();
        setupSpinner();
        setupListeners();
        loadTasks();
    }
    
    private void initializeViews() {
        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        spinnerPriority = findViewById(R.id.spinnerPriority);
        btnAddTask = findViewById(R.id.btnAddTask);
        btnShowAll = findViewById(R.id.btnShowAll);
        btnShowPending = findViewById(R.id.btnShowPending);
        btnShowCompleted = findViewById(R.id.btnShowCompleted);
        listViewTasks = findViewById(R.id.listViewTasks);
        tvTaskCount = findViewById(R.id.tvTaskCount);
        tvEmptyMessage = findViewById(R.id.tvEmptyMessage);
        
        currentTasks = new ArrayList<>();
        taskAdapter = new TaskAdapter(this, currentTasks);
        taskAdapter.setTaskActionListener(this);
        listViewTasks.setAdapter(taskAdapter);
    }
    
    private void initializeDatabase() {
        taskDAO = new TaskDAO(this);
        taskDAO.open();
    }
    
    private void setupSpinner() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.priority_options, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPriority.setAdapter(adapter);
        spinnerPriority.setSelection(1); // MÉDIA como padrão
    }
    
    private void setupListeners() {
        btnAddTask.setOnClickListener(v -> {
            if (editingTask == null) {
                addNewTask();
            } else {
                updateTask();
            }
        });
        
        btnShowAll.setOnClickListener(v -> {
            currentFilter = FilterType.ALL;
            updateFilterButtons();
            loadTasks();
        });
        
        btnShowPending.setOnClickListener(v -> {
            currentFilter = FilterType.PENDING;
            updateFilterButtons();
            loadTasks();
        });
        
        btnShowCompleted.setOnClickListener(v -> {
            currentFilter = FilterType.COMPLETED;
            updateFilterButtons();
            loadTasks();
        });
    }
    
    private void addNewTask() {
        String title = etTitle.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        
        if (title.isEmpty()) {
            Toast.makeText(this, R.string.task_title_required, Toast.LENGTH_SHORT).show();
            etTitle.requestFocus();
            return;
        }
        
        String priority = getPriorityValue();
        Task newTask = new Task(title, description);
        newTask.setPriority(priority);
        
        long result = taskDAO.insertTask(newTask);
        
        if (result > 0) {
            Toast.makeText(this, R.string.task_added_success, Toast.LENGTH_SHORT).show();
            clearInputFields();
            loadTasks();
        } else {
            Toast.makeText(this, "Erro ao adicionar tarefa", Toast.LENGTH_SHORT).show();
        }
    }
    
    private void updateTask() {
        String title = etTitle.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        
        if (title.isEmpty()) {
            Toast.makeText(this, R.string.task_title_required, Toast.LENGTH_SHORT).show();
            etTitle.requestFocus();
            return;
        }
        
        editingTask.setTitle(title);
        editingTask.setDescription(description);
        editingTask.setPriority(getPriorityValue());
        
        int result = taskDAO.updateTask(editingTask);
        
        if (result > 0) {
            Toast.makeText(this, R.string.task_updated_success, Toast.LENGTH_SHORT).show();
            clearInputFields();
            cancelEdit();
            loadTasks();
        } else {
            Toast.makeText(this, "Erro ao atualizar tarefa", Toast.LENGTH_SHORT).show();
        }
    }
    
    private String getPriorityValue() {
        String[] priorities = getResources().getStringArray(R.array.priority_values);
        int selectedIndex = spinnerPriority.getSelectedItemPosition();
        return priorities[selectedIndex];
    }
    
    private void clearInputFields() {
        etTitle.setText("");
        etDescription.setText("");
        spinnerPriority.setSelection(1); // MÉDIA
    }
    
    private void loadTasks() {
        List<Task> tasks;
        
        switch (currentFilter) {
            case PENDING:
                tasks = taskDAO.getTasksByStatus(false);
                break;
            case COMPLETED:
                tasks = taskDAO.getTasksByStatus(true);
                break;
            default:
                tasks = taskDAO.getAllTasks();
                break;
        }
        
        currentTasks.clear();
        currentTasks.addAll(tasks);
        taskAdapter.notifyDataSetChanged();
        
        updateTaskCountDisplay();
        updateEmptyState();
    }
    
    private void updateTaskCountDisplay() {
        int completedCount = taskDAO.getCompletedTaskCount();
        int totalCount = taskDAO.getTotalTaskCount();
        tvTaskCount.setText(completedCount + "/" + totalCount);
    }
    
    private void updateEmptyState() {
        if (currentTasks.isEmpty()) {
            listViewTasks.setVisibility(View.GONE);
            tvEmptyMessage.setVisibility(View.VISIBLE);
        } else {
            listViewTasks.setVisibility(View.VISIBLE);
            tvEmptyMessage.setVisibility(View.GONE);
        }
    }
    
    private void updateFilterButtons() {
        // Reset all buttons
        btnShowAll.setBackgroundColor(getColor(android.R.color.darker_gray));
        btnShowPending.setBackgroundColor(getColor(android.R.color.darker_gray));
        btnShowCompleted.setBackgroundColor(getColor(android.R.color.darker_gray));
        
        // Highlight active button
        switch (currentFilter) {
            case ALL:
                btnShowAll.setBackgroundColor(getColor(android.R.color.holo_blue_light));
                break;
            case PENDING:
                btnShowPending.setBackgroundColor(getColor(android.R.color.holo_orange_light));
                break;
            case COMPLETED:
                btnShowCompleted.setBackgroundColor(getColor(android.R.color.holo_green_light));
                break;
        }
    }
    
    private void startEditMode(Task task) {
        editingTask = task;
        
        etTitle.setText(task.getTitle());
        etDescription.setText(task.getDescription());
        
        // Configurar spinner de prioridade
        String[] priorities = getResources().getStringArray(R.array.priority_values);
        for (int i = 0; i < priorities.length; i++) {
            if (priorities[i].equals(task.getPriority())) {
                spinnerPriority.setSelection(i);
                break;
            }
        }
        
        btnAddTask.setText(R.string.update);
        etTitle.requestFocus();
    }
    
    private void cancelEdit() {
        editingTask = null;
        btnAddTask.setText("Adicionar");
    }
    
    // Implementação da interface TaskActionListener
    @Override
    public void onTaskCompletionToggled(Task task) {
        taskDAO.updateTask(task);
        updateTaskCountDisplay();
        
        // Se estivermos filtrando, recarregar para remover/adicionar tarefas do filtro
        if (currentFilter != FilterType.ALL) {
            loadTasks();
        }
    }
    
    @Override
    public void onTaskEdit(Task task) {
        startEditMode(task);
    }
    
    @Override
    public void onTaskDelete(Task task) {
        new AlertDialog.Builder(this)
                .setTitle("Confirmar Exclusão")
                .setMessage(R.string.confirm_delete_task)
                .setPositiveButton(R.string.yes, (dialog, which) -> {
                    int result = taskDAO.deleteTask(task.getId());
                    if (result > 0) {
                        Toast.makeText(this, R.string.task_deleted_success, Toast.LENGTH_SHORT).show();
                        loadTasks();
                        
                        // Se estivermos editando esta tarefa, cancelar edição
                        if (editingTask != null && editingTask.getId() == task.getId()) {
                            clearInputFields();
                            cancelEdit();
                        }
                    } else {
                        Toast.makeText(this, "Erro ao excluir tarefa", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton(R.string.no, null)
                .show();
    }
    
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (taskDAO != null) {
            taskDAO.close();
        }
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        if (taskDAO != null) {
            taskDAO.open();
            loadTasks();
        }
    }
    
    @Override
    protected void onPause() {
        super.onPause();
        if (taskDAO != null) {
            taskDAO.close();
        }
    }
}