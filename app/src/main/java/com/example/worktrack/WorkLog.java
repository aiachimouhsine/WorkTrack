package com.example.worktrack;


public class WorkLog {
    int id;
    String date, start, end;
    double hours, rate, earnings;
    int worked;

    // Constructor to easily create objects from database rows
    public WorkLog(int id, String date, String start, String end, double hours, double rate, double earnings, int worked) {
        this.id = id;
        this.date = date;
        this.start = start;
        this.end = end;
        this.hours = hours;
        this.rate = rate;
        this.earnings = earnings;
        this.worked = worked;
    }
}
