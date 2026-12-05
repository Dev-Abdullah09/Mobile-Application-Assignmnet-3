package com.example.supppstudent;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class StudentDbHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "student_hub.db";
    public StudentDbHelper(Context context) { super(context, DB_NAME, null, 1); }

    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE subjects (_id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, detail TEXT)");
        db.execSQL("CREATE TABLE assignments (_id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, detail TEXT)");
        db.execSQL("INSERT INTO subjects(name,detail) VALUES ('Object Oriented Programming','CS201 • 3 credit hours')");
        db.execSQL("INSERT INTO subjects(name,detail) VALUES ('Database Systems','CS205 • 3 credit hours')");
        db.execSQL("INSERT INTO subjects(name,detail) VALUES ('Mobile Application Development','CS310 • Java + XML')");
        db.execSQL("INSERT INTO assignments(name,detail) VALUES ('Android Assignment 3','Due: Add your submission date')");
        db.execSQL("INSERT INTO assignments(name,detail) VALUES ('Database Project','Status: In progress')");
    }
    @Override public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS subjects"); db.execSQL("DROP TABLE IF EXISTS assignments"); onCreate(db);
    }
    public long add(String table, String name, String detail) {
        ContentValues cv = new ContentValues(); cv.put("name", name); cv.put("detail", detail);
        return getWritableDatabase().insert(table, null, cv);
    }
    public void update(String table, long id, String name, String detail) {
        ContentValues cv = new ContentValues(); cv.put("name", name); cv.put("detail", detail);
        getWritableDatabase().update(table, cv, "_id=?", new String[]{String.valueOf(id)});
    }
    public void delete(String table, long id) { getWritableDatabase().delete(table, "_id=?", new String[]{String.valueOf(id)}); }
    public List<Record> getAll(String table) {
        List<Record> result = new ArrayList<>();
        try (Cursor c = getReadableDatabase().rawQuery("SELECT _id,name,detail FROM " + table + " ORDER BY _id DESC", null)) {
            while (c.moveToNext()) result.add(new Record(c.getLong(0), c.getString(1), c.getString(2)));
        }
        return result;
    }
}
