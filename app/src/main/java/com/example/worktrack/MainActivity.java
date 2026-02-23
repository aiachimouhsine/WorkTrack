package com.example.worktrack;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    DatabaseHelper db;

    TextView tvToday, tvWeek, tvMonth;
    MaterialButton btnAdd, btnHistory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DatabaseHelper(this);

        tvToday = findViewById(R.id.tvTodayEarnings);
        tvWeek = findViewById(R.id.tvWeekEarnings);
        tvMonth = findViewById(R.id.tvMonthEarnings);

        btnAdd = findViewById(R.id.btnAddToday);
        btnHistory = findViewById(R.id.btnHistory);

        btnAdd.setOnClickListener(v ->
                startActivity(new Intent(this, TodayEntry.class)));

        btnHistory.setOnClickListener(v ->
                startActivity(new Intent(this, History.class)));

        loadEarnings();
    }

    void loadEarnings() {

        SQLiteDatabase database = db.getReadableDatabase();

        double todayTotal = 0;
        double weekTotal = 0;
        double monthTotal = 0;

        String today = new SimpleDateFormat("yyyy-MM-dd",
                Locale.getDefault()).format(new Date());

        // Today earnings
        Cursor c = database.rawQuery(
                "SELECT SUM(earnings) FROM WorkDay WHERE date=? AND worked=1",
                new String[]{today});

        if (c.moveToFirst())
            todayTotal = c.getDouble(0);
        c.close();

        // Week earnings
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_WEEK,
                cal.getFirstDayOfWeek());

        String weekStart = new SimpleDateFormat("yyyy-MM-dd",
                Locale.getDefault()).format(cal.getTime());

        c = database.rawQuery(
                "SELECT SUM(earnings) FROM WorkDay WHERE date>=? AND worked=1",
                new String[]{weekStart});

        if (c.moveToFirst())
            weekTotal = c.getDouble(0);
        c.close();

        // Month earnings
        String monthStart = new SimpleDateFormat("yyyy-MM-01",
                Locale.getDefault()).format(new Date());

        c = database.rawQuery(
                "SELECT SUM(earnings) FROM WorkDay WHERE date>=? AND worked=1",
                new String[]{monthStart});

        if (c.moveToFirst())
            monthTotal = c.getDouble(0);
        c.close();

        tvToday.setText("Today: " + todayTotal + " DH");
        tvWeek.setText("This week: " + weekTotal + " DH");
        tvMonth.setText("This month: " + monthTotal + " DH");
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadEarnings(); // refresh data
    }
}