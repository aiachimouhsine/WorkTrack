package com.example.worktrack;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "work.db";
    public static final int DB_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Table for each work day (Removed the unused Settings table)
        db.execSQL("CREATE TABLE WorkDay(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "date TEXT," +
                "start TEXT," +
                "eend TEXT," +
                "hours REAL," +
                "rate REAL," +
                "earnings REAL," +
                "worked INTEGER)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS WorkDay");
        onCreate(db);
    }

    // --- NEW: Fetch all logs for the History Screen ---
    public List<WorkLog> getAllLogs() {
        List<WorkLog> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        // Fetch everything, ordering by newest first
        Cursor c = db.rawQuery("SELECT * FROM WorkDay ORDER BY id DESC", null);

        if (c.moveToFirst()) {
            do {
                list.add(new WorkLog(
                        c.getInt(0), c.getString(1), c.getString(2),
                        c.getString(3), c.getDouble(4), c.getDouble(5),
                        c.getDouble(6), c.getInt(7)
                ));
            } while (c.moveToNext());
        }
        c.close();
        return list;
    }

    // --- NEW: Delete a specific log ---
    public void deleteLog(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("WorkDay", "id=?", new String[]{String.valueOf(id)});
    }
}