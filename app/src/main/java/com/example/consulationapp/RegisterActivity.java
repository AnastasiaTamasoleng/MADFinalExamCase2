package com.example.consulationapp;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class RegisterActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        DatabaseHelper db = new DatabaseHelper(this);
        EditText name = findViewById(R.id.etName);
        EditText username = findViewById(R.id.etUsername);
        EditText password = findViewById(R.id.etPassword);
        RadioButton student = findViewById(R.id.rbStudent);

        findViewById(R.id.btnSave).setOnClickListener(v -> {
            String n = name.getText().toString().trim();
            String u = username.getText().toString().trim();
            String p = password.getText().toString();
            if (n.isEmpty() || u.isEmpty() || p.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else if (db.register(n, u, p, student.isChecked() ? "student" : "lecturer")) {
                Toast.makeText(this, "Registered, please login", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Username already used", Toast.LENGTH_SHORT).show();
            }
        });
    }
}