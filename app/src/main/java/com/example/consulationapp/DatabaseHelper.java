package com.example.consulationapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public DatabaseHelper(Context context) {
        super(context, "consultation.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE users (id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "name TEXT, username TEXT UNIQUE, password TEXT, role TEXT)");
        db.execSQL("CREATE TABLE consultations (id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "student_id INTEGER, topic TEXT, description TEXT, date TEXT, semester TEXT, "
                + "status TEXT DEFAULT 'Pending', feedback TEXT DEFAULT '-')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS users");
        db.execSQL("DROP TABLE IF EXISTS consultations");
        onCreate(db);
    }

    // returns false if username is already used
    public boolean register(String name, String username, String password, String role) {
        ContentValues v = new ContentValues();
        v.put("name", name);
        v.put("username", username);
        v.put("password", password);
        v.put("role", role);
        return getWritableDatabase().insert("users", null, v) != -1;
    }

    public Cursor login(String username, String password) {
        return getReadableDatabase().rawQuery(
                "SELECT id, name, role FROM users WHERE username=? AND password=?",
                new String[]{username, password});
    }

    public void addConsultation(int studentId, String topic, String description,
                                String date, String semester) {
        ContentValues v = new ContentValues();
        v.put("student_id", studentId);
        v.put("topic", topic);
        v.put("description", description);
        v.put("date", date);
        v.put("semester", semester);
        getWritableDatabase().insert("consultations", null, v);
    }

    public Cursor getStudents() {
        return getReadableDatabase().rawQuery(
                "SELECT id, name, username FROM users WHERE role='student' ORDER BY name", null);
    }

    public Cursor getConsultations(int studentId) {
        return getReadableDatabase().rawQuery(
                "SELECT id, topic, description, date, semester, status, feedback "
                        + "FROM consultations WHERE student_id=? ORDER BY id DESC",
                new String[]{String.valueOf(studentId)});
    }

    public boolean hasRecord(int studentId, String semester) {
        Cursor c = getReadableDatabase().rawQuery(
                "SELECT id FROM consultations WHERE student_id=? AND semester=?",
                new String[]{String.valueOf(studentId), semester});
        boolean found = c.getCount() > 0;
        c.close();
        return found;
    }

    public void giveFeedback(int consultationId, String feedback, String status) {
        ContentValues v = new ContentValues();
        v.put("feedback", feedback);
        v.put("status", status);
        getWritableDatabase().update("consultations", v, "id=?",
                new String[]{String.valueOf(consultationId)});
    }
}