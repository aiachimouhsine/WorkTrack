package com.example.worktrack;

import android.app.TimePickerDialog;
import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.material.textfield.TextInputEditText;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class TodayEntry extends AppCompatActivity {

    DatabaseHelper db;
    MaterialSwitch switchWorked;
    TextInputEditText txtStart, txtEnd, txtRate;
    MaterialButton btnSave;

    String startTime = "";
    String endTime = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_today_entry);

        db = new DatabaseHelper(this);

        switchWorked = findViewById(R.id.switchWorked);
        txtStart = findViewById(R.id.btnStart);
        txtEnd = findViewById(R.id.btnEnd);
        txtRate = findViewById(R.id.etRate);
        btnSave = findViewById(R.id.btnSave);

        txtStart.setOnClickListener(v -> pickTime(true));
        txtEnd.setOnClickListener(v -> pickTime(false));
        btnSave.setOnClickListener(v -> saveDay());
    }

    void pickTime(boolean isStart) {

        Calendar c = Calendar.getInstance();

        TimePickerDialog dialog = new TimePickerDialog(this,
                (view, hour, minute) -> {

                    String time = hour + ":" + minute;

                    if (isStart) {
                        startTime = time;
                        txtStart.setText(time);
                    } else {
                        endTime = time;
                        txtEnd.setText(time);
                    }

                },
                c.get(Calendar.HOUR_OF_DAY),
                c.get(Calendar.MINUTE),
                true);

        dialog.show();
    }

    void saveDay() {

        SQLiteDatabase database = db.getWritableDatabase();
        ContentValues cv = new ContentValues();

        String today = new SimpleDateFormat("yyyy-MM-dd",
                Locale.getDefault()).format(new Date());

        // If user did not work
        if (!switchWorked.isChecked()) {

            cv.put("date", today);
            cv.put("worked", 0);

            database.insert("WorkDay", null, cv);

            Toast.makeText(this,
                    "Saved as off day",
                    Toast.LENGTH_SHORT).show();

            finish();
            return;
        }

        // If worked
        if (startTime.equals("") || endTime.equals("")) {
            Toast.makeText(this,
                    "Select times first",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        // Simple hour calculation
        String[] startParts = startTime.split(":");
        String[] endParts = endTime.split(":");

        int startHour = Integer.parseInt(startParts[0]);
        int endHour = Integer.parseInt(endParts[0]);

        int hours = endHour - startHour;

        double rate = 0;

        if (txtRate.getText() != null &&
                !txtRate.getText().toString().equals("")) {

            rate = Double.parseDouble(
                    txtRate.getText().toString());
        }

        double earnings = hours * rate;

        cv.put("date", today);
        cv.put("start", startTime);
        cv.put("eend", endTime);
        cv.put("hours", hours);
        cv.put("rate", rate);
        cv.put("earnings", earnings);
        cv.put("worked", 1);

        database.insert("WorkDay", null, cv);

        Toast.makeText(this,
                "Saved successfully",
                Toast.LENGTH_SHORT).show();

        finish();
    }
}