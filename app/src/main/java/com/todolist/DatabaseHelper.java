package com.todolist;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    
    // Informações do banco de dados
    private static final String DATABASE_NAME = "TodoListDB";
    private static final int DATABASE_VERSION = 1;
    
    // Nome da tabela
    public static final String TABLE_TASKS = "tasks";
    
    // Colunas da tabela
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_TITLE = "title";
    public static final String COLUMN_DESCRIPTION = "description";
    public static final String COLUMN_IS_COMPLETED = "is_completed";
    public static final String COLUMN_CREATED_DATE = "created_date";
    public static final String COLUMN_PRIORITY = "priority";
    
    // Script de criação da tabela
    private static final String CREATE_TABLE_TASKS = 
        "CREATE TABLE " + TABLE_TASKS + " (" +
        COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
        COLUMN_TITLE + " TEXT NOT NULL, " +
        COLUMN_DESCRIPTION + " TEXT, " +
        COLUMN_IS_COMPLETED + " INTEGER DEFAULT 0, " +
        COLUMN_CREATED_DATE + " TEXT NOT NULL, " +
        COLUMN_PRIORITY + " TEXT DEFAULT 'MEDIUM'" +
        ");";
    
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }
    
    @Override
    public void onCreate(SQLiteDatabase db) {
        // Criar a tabela de tarefas
        db.execSQL(CREATE_TABLE_TASKS);
        
        // Inserir algumas tarefas de exemplo
        insertSampleData(db);
    }
    
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Drop da tabela existente se existir
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TASKS);
        
        // Recriar a tabela
        onCreate(db);
    }
    
    private void insertSampleData(SQLiteDatabase db) {
        // Inserir algumas tarefas de exemplo para demonstração
        db.execSQL("INSERT INTO " + TABLE_TASKS + " (" + 
                   COLUMN_TITLE + ", " + COLUMN_DESCRIPTION + ", " + 
                   COLUMN_CREATED_DATE + ", " + COLUMN_PRIORITY + ") VALUES " +
                   "('Estudar Android', 'Revisar conceitos de SQLite e ListView', datetime('now'), 'HIGH');");
        
        db.execSQL("INSERT INTO " + TABLE_TASKS + " (" + 
                   COLUMN_TITLE + ", " + COLUMN_DESCRIPTION + ", " + 
                   COLUMN_CREATED_DATE + ", " + COLUMN_PRIORITY + ") VALUES " +
                   "('Fazer compras', 'Comprar leite, pão e ovos', datetime('now'), 'MEDIUM');");
        
        db.execSQL("INSERT INTO " + TABLE_TASKS + " (" + 
                   COLUMN_TITLE + ", " + COLUMN_DESCRIPTION + ", " + 
                   COLUMN_CREATED_DATE + ", " + COLUMN_PRIORITY + ") VALUES " +
                   "('Exercitar-se', 'Correr 30 minutos no parque', datetime('now'), 'LOW');");
    }
}