package com.example.ecostayappfinal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "EcoStay.db";
    private static final int DATABASE_VERSION = 3;


    private static final String TABLE_USERS = "users";
    private static final String COL_USER_ID = "id";
    private static final String COL_USER_NAME = "name";
    private static final String COL_USER_EMAIL = "email";
    private static final String COL_USER_PASSWORD = "password";


    private static final String TABLE_BOOKINGS = "bookings";
    private static final String COL_BOOKING_ID = "id";
    private static final String COL_BOOKING_ROOM_NAME = "room_name";
    private static final String COL_BOOKING_PRICE = "price";


    private static final String TABLE_MESSAGES = "contact_messages";
    private static final String COL_MESSAGE_ID = "id";
    private static final String COL_MESSAGE_NAME = "name";
    private static final String COL_MESSAGE_EMAIL = "email";
    private static final String COL_MESSAGE_TEXT = "message";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("CREATE TABLE " + TABLE_USERS + " (" +
                COL_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_USER_NAME + " TEXT, " +
                COL_USER_EMAIL + " TEXT UNIQUE, " +
                COL_USER_PASSWORD + " TEXT)");


        db.execSQL("CREATE TABLE " + TABLE_BOOKINGS + " (" +
                COL_BOOKING_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_BOOKING_ROOM_NAME + " TEXT, " +
                COL_BOOKING_PRICE + " TEXT)");


        db.execSQL("CREATE TABLE " + TABLE_MESSAGES + " (" +
                COL_MESSAGE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_MESSAGE_NAME + " TEXT, " +
                COL_MESSAGE_EMAIL + " TEXT, " +
                COL_MESSAGE_TEXT + " TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOKINGS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MESSAGES);
        onCreate(db);
    }


    public boolean insertUser(String name, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_USER_NAME, name);
        values.put(COL_USER_EMAIL, email);
        values.put(COL_USER_PASSWORD, password);
        long result = db.insert(TABLE_USERS, null, values);
        return result != -1;
    }


    public boolean checkUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_USERS + " WHERE " +
                        COL_USER_EMAIL + "=? AND " + COL_USER_PASSWORD + "=?",
                new String[]{email, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }


    public boolean saveBooking(String roomName, String price) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_BOOKING_ROOM_NAME, roomName);
        values.put(COL_BOOKING_PRICE, price);
        long result = db.insert(TABLE_BOOKINGS, null, values);
        return result != -1;
    }


    public Cursor getAllBookings() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_BOOKINGS, null);
    }


    public boolean deleteBooking(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_BOOKINGS, COL_BOOKING_ID + "=?", new String[]{String.valueOf(id)});
        return result > 0;
    }


    public boolean saveContactMessage(String name, String email, String message) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_MESSAGE_NAME, name);
        values.put(COL_MESSAGE_EMAIL, email);
        values.put(COL_MESSAGE_TEXT, message);
        long result = db.insert(TABLE_MESSAGES, null, values);
        return result != -1;
    }

    public List<ContactMessage> getAllMessages() {
        List<ContactMessage> messages = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_MESSAGES, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_MESSAGE_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(COL_MESSAGE_NAME));
                String email = cursor.getString(cursor.getColumnIndexOrThrow(COL_MESSAGE_EMAIL));
                String text = cursor.getString(cursor.getColumnIndexOrThrow(COL_MESSAGE_TEXT));

                messages.add(new ContactMessage(id, name, email, text));
            } while (cursor.moveToNext());
        }

        cursor.close();
        return messages;
    }
}
