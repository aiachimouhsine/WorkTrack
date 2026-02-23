package com.example.worktrack;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class History extends AppCompatActivity {

    RecyclerView recyclerView;
    HistoryAdapter adapter;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        db = new DatabaseHelper(this);
        loadData();
    }

    private void loadData() {
        List<WorkLog> logs = db.getAllLogs();
        adapter = new HistoryAdapter(this, logs, db);
        recyclerView.setAdapter(adapter);
    }
}