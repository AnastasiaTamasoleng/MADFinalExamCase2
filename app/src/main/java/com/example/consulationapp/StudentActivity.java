package com.example.consulationapp;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class StudentActivity extends Activity {
    private DatabaseHelper db;
    private int studentId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student);

        db = new DatabaseHelper(this);
        studentId = getIntent().getIntExtra("id", 0);
        ((TextView) findViewById(R.id.tvTitle))
                .setText("Hi, " + getIntent().getStringExtra("name"));

        EditText topic = findViewById(R.id.etTopic);
        EditText description = findViewById(R.id.etDescription);

        findViewById(R.id.btnAdd).setOnClickListener(v -> {
            String t = topic.getText().toString().trim();
            String d = description.getText().toString().trim();
            if (t.isEmpty() || d.isEmpty()) {
                Toast.makeText(this, "Please fill topic and description", Toast.LENGTH_SHORT).show();
                return;
            }
            String date = new SimpleDateFormat("dd-MM-yyyy", Locale.US).format(new Date());
            db.addConsultation(studentId, t, d, date, currentSemester());
            topic.setText("");
            description.setText("");
            load();
        });

        findViewById(R.id.btnLogout).setOnClickListener(v -> finish());
        load();
    }

    // Ganjil: Aug - Jan, Genap: Feb - Jul
    private String currentSemester() {
        Calendar now = Calendar.getInstance();
        int year = now.get(Calendar.YEAR);
        int month = now.get(Calendar.MONTH) + 1;
        if (month >= 8) return "Ganjil " + year + "/" + (year + 1);
        if (month == 1) return "Ganjil " + (year - 1) + "/" + year;
        return "Genap " + (year - 1) + "/" + year;
    }

    private void load() {
        findViewById(R.id.tvWarning).setVisibility(
                db.hasRecord(studentId, currentSemester()) ? TextView.GONE : TextView.VISIBLE);

        List<String> items = new ArrayList<>();
        List<String> details = new ArrayList<>();
        Cursor c = db.getConsultations(studentId);
        while (c.moveToNext()) {
            items.add(c.getString(1) + "\n" + c.getString(3) + " | " + c.getString(5));
            details.add("Topic: " + c.getString(1) + "\n\n" + c.getString(2)
                    + "\n\nSemester: " + c.getString(4)
                    + "\nStatus: " + c.getString(5)
                    + "\nFeedback: " + c.getString(6));
        }
        c.close();

        ListView list = findViewById(R.id.lvConsultations);
        list.setAdapter(new ArrayAdapter<>(this, R.layout.item_card, items));
        list.setOnItemClickListener((parent, view, position, id) ->
                new AlertDialog.Builder(this)
                        .setTitle("Consultation")
                        .setMessage(details.get(position))
                        .setPositiveButton("OK", null)
                        .show());
    }
}