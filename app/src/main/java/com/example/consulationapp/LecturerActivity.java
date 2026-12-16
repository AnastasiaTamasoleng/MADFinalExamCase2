package com.example.consulationapp;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.*;
import java.text.SimpleDateFormat;
import java.util.*;

// Shows the student list, or one student's consultations when "studentId" is given
public class LecturerActivity extends Activity {
    private DatabaseHelper db;
    private int studentId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lecturer);
        db = new DatabaseHelper(this);
        studentId = getIntent().getIntExtra("studentId", 0);

        Button back = findViewById(R.id.btnBack);
        if (studentId != 0) {
            back.setText("Back");
            ((TextView) findViewById(R.id.tvTitle))
                    .setText(getIntent().getStringExtra("studentName"));
        }
        back.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        List<String> items = new ArrayList<>();
        List<Integer> ids = new ArrayList<>();
        List<String> extras = new ArrayList<>();

        Cursor c = studentId == 0 ? db.getStudents() : db.getConsultations(studentId);
        while (c.moveToNext()) {
            ids.add(c.getInt(0));
            if (studentId == 0) {
                items.add(c.getString(1) + " (" + c.getString(2) + ")");
                extras.add(c.getString(1));
            } else {
                items.add(c.getString(1) + "\n" + c.getString(3) + " | " + c.getString(5));
                extras.add("Topic: " + c.getString(1) + "\n\n" + c.getString(2)
                        + "\n\nDate: " + c.getString(3)
                        + "\nSemester: " + c.getString(4)
                        + "\nStatus: " + c.getString(5)
                        + "\nFeedback: " + c.getString(6));
            }
        }
        c.close();

        ListView list = findViewById(R.id.lvData);
        list.setAdapter(new ArrayAdapter<>(this, R.layout.item_card, items));
        list.setOnItemClickListener((parent, view, position, id) -> {
            Intent i;
            if (studentId == 0) {
                i = new Intent(this, LecturerActivity.class);
                i.putExtra("studentId", (int) ids.get(position));
                i.putExtra("studentName", extras.get(position));
            } else {
                i = new Intent(this, DetailActivity.class);
                i.putExtra("consultationId", (int) ids.get(position));
                i.putExtra("detail", extras.get(position));
            }
            startActivity(i);
        });
    }
}