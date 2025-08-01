package com.todolist;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;

public class TaskDAO {
    
    private SQLiteDatabase database;
    private DatabaseHelper dbHelper;
    
    public TaskDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }
    
    public void open() {
        database = dbHelper.getWritableDatabase();
    }
    
    public void close() {
        dbHelper.close();
    }
    
    // Inserir nova tarefa
    public long insertTask(Task task) {
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMN_TITLE, task.getTitle());
        values.put(DatabaseHelper.COLUMN_DESCRIPTION, task.getDescription());
        values.put(DatabaseHelper.COLUMN_IS_COMPLETED, task.isCompleted() ? 1 : 0);
        values.put(DatabaseHelper.COLUMN_CREATED_DATE, task.getCreatedDate());
        values.put(DatabaseHelper.COLUMN_PRIORITY, task.getPriority());
        
        return database.insert(DatabaseHelper.TABLE_TASKS, null, values);
    }
    
    // Buscar todas as tarefas
    public List<Task> getAllTasks() {
        List<Task> tasks = new ArrayList<>();
        
        Cursor cursor = database.query(
            DatabaseHelper.TABLE_TASKS,
            null,
            null,
            null,
            null,
            null,
            DatabaseHelper.COLUMN_ID + " DESC"
        );
        
        if (cursor.moveToFirst()) {
            do {
                Task task = cursorToTask(cursor);
                tasks.add(task);
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        return tasks;
    }
    
    // Buscar tarefa por ID
    public Task getTaskById(int id) {
        Cursor cursor = database.query(
            DatabaseHelper.TABLE_TASKS,
            null,
            DatabaseHelper.COLUMN_ID + " = ?",
            new String[]{String.valueOf(id)},
            null,
            null,
            null
        );
        
        Task task = null;
        if (cursor.moveToFirst()) {
            task = cursorToTask(cursor);
        }
        
        cursor.close();
        return task;
    }
    
    // Atualizar tarefa
    public int updateTask(Task task) {
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMN_TITLE, task.getTitle());
        values.put(DatabaseHelper.COLUMN_DESCRIPTION, task.getDescription());
        values.put(DatabaseHelper.COLUMN_IS_COMPLETED, task.isCompleted() ? 1 : 0);
        values.put(DatabaseHelper.COLUMN_PRIORITY, task.getPriority());
        
        return database.update(
            DatabaseHelper.TABLE_TASKS,
            values,
            DatabaseHelper.COLUMN_ID + " = ?",
            new String[]{String.valueOf(task.getId())}
        );
    }
    
    // Marcar tarefa como concluída/não concluída
    public int toggleTaskCompletion(int taskId) {
        Task task = getTaskById(taskId);
        if (task != null) {
            task.setCompleted(!task.isCompleted());
            return updateTask(task);
        }
        return 0;
    }
    
    // Deletar tarefa
    public int deleteTask(int taskId) {
        return database.delete(
            DatabaseHelper.TABLE_TASKS,
            DatabaseHelper.COLUMN_ID + " = ?",
            new String[]{String.valueOf(taskId)}
        );
    }
    
    // Buscar tarefas por status
    public List<Task> getTasksByStatus(boolean isCompleted) {
        List<Task> tasks = new ArrayList<>();
        
        Cursor cursor = database.query(
            DatabaseHelper.TABLE_TASKS,
            null,
            DatabaseHelper.COLUMN_IS_COMPLETED + " = ?",
            new String[]{isCompleted ? "1" : "0"},
            null,
            null,
            DatabaseHelper.COLUMN_ID + " DESC"
        );
        
        if (cursor.moveToFirst()) {
            do {
                Task task = cursorToTask(cursor);
                tasks.add(task);
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        return tasks;
    }
    
    // Buscar tarefas por prioridade
    public List<Task> getTasksByPriority(String priority) {
        List<Task> tasks = new ArrayList<>();
        
        Cursor cursor = database.query(
            DatabaseHelper.TABLE_TASKS,
            null,
            DatabaseHelper.COLUMN_PRIORITY + " = ?",
            new String[]{priority},
            null,
            null,
            DatabaseHelper.COLUMN_ID + " DESC"
        );
        
        if (cursor.moveToFirst()) {
            do {
                Task task = cursorToTask(cursor);
                tasks.add(task);
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        return tasks;
    }
    
    // Converter cursor para objeto Task
    private Task cursorToTask(Cursor cursor) {
        int id = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_ID));
        String title = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_TITLE));
        String description = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_DESCRIPTION));
        boolean isCompleted = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_IS_COMPLETED)) == 1;
        String createdDate = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_CREATED_DATE));
        String priority = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_PRIORITY));
        
        return new Task(id, title, description, isCompleted, createdDate, priority);
    }
    
    // Contar total de tarefas
    public int getTotalTaskCount() {
        Cursor cursor = database.rawQuery("SELECT COUNT(*) FROM " + DatabaseHelper.TABLE_TASKS, null);
        int count = 0;
        if (cursor.moveToFirst()) {
            count = cursor.getInt(0);
        }
        cursor.close();
        return count;
    }
    
    // Contar tarefas concluídas
    public int getCompletedTaskCount() {
        Cursor cursor = database.rawQuery(
            "SELECT COUNT(*) FROM " + DatabaseHelper.TABLE_TASKS + 
            " WHERE " + DatabaseHelper.COLUMN_IS_COMPLETED + " = 1", null);
        int count = 0;
        if (cursor.moveToFirst()) {
            count = cursor.getInt(0);
        }
        cursor.close();
        return count;
    }
}