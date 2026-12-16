package com.example.consulationapp;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        DatabaseHelper db = new DatabaseHelper(this);
        EditText username = findViewById(R.id.etUsername);
        EditText password = findViewById(R.id.etPassword);

        findViewById(R.id.btnRegister).setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));

        findViewById(R.id.btnLogin).setOnClickListener(v -> {
            Cursor c = db.login(username.getText().toString().trim(), password.getText().toString());
            if (c.moveToFirst()) {
                Class<?> target = c.getString(2).equals("student")
                        ? StudentActivity.class : LecturerActivity.class;
                Intent i = new Intent(this, target);
                if (target == StudentActivity.class) {
                    i.putExtra("id", c.getInt(0));
                    i.putExtra("name", c.getString(1));
                }
                username.setText("");
                password.setText("");
                startActivity(i);
            } else {
                Toast.makeText(this, "Wrong username or password", Toast.LENGTH_SHORT).show();
            }
            c.close();
        });
    }
}