package com.example.myapplication3;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.icu.number.CompactNotation;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    public DatabaseHelper(Context c)
    {
        super(c, "App.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE Users(Id INTEGER PRIMARY KEY AUTOINCREMENT, login text unique, pass text)");
        db.execSQL("create table Expenses(Id INTEGER PRIMARY KEY AUTOINCREMENT, userId integer, title text, sum text)");

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }

    public boolean Register(String login, String pass)
    {
        ContentValues cv = new ContentValues();
        cv.put("login", login);
        cv.put("pass", pass);
        return getWritableDatabase().insert("users", null, cv) != -1;
    }

    public int Login(String login, String pass)
    {
        Cursor c = getReadableDatabase().rawQuery("select Id from Users where login = ? and pass = ?", new String[]{login, pass});
        int id = c.moveToFirst() ? c.getInt(0) : -1;
        c.close();
        return id;
    }

    public void AddExpense(int userId, String title, String sum)
    {
        ContentValues cv = new ContentValues();
        cv.put("userId", userId);
        cv.put("title", title);
        cv.put("sum", sum);
        getWritableDatabase().insert("Expenses", null , cv);
    }

    public ArrayList<String> GetExpenses(int userId)
    {
        ArrayList<String> list = new ArrayList<>();
        Cursor c = getReadableDatabase().rawQuery("select title, sum from Expenses where userId = ?", new String[]{String.valueOf(userId)});
        while(c.moveToNext())
        {
            list.add(c.getString(0) + ": " + c.getString(1) + " руб.");

        }
        c.close();
        return list;
    }
}
