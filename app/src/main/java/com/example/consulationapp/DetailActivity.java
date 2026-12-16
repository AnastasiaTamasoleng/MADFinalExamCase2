package com.example.consulationapp;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class DetailActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        ((TextView) findViewById(R.id.tvDetail)).setText(getIntent().getStringExtra("detail"));
        findViewById(R.id.btnApprove).setOnClickListener(v -> save("Approved"));
        findViewById(R.id.btnReject).setOnClickListener(v -> save("Rejected"));
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }

    private void save(String status) {
        String feedback = ((EditText) findViewById(R.id.etFeedback)).getText().toString().trim();
        if (feedback.isEmpty()) {
            Toast.makeText(this, "Please write feedback", Toast.LENGTH_SHORT).show();
            return;
        }
        new DatabaseHelper(this).giveFeedback(
                getIntent().getIntExtra("consultationId", 0), feedback, status);
        Toast.makeText(this, status, Toast.LENGTH_SHORT).show();
        finish();
    }
}