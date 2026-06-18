package com.example.ecostayappfinal;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MyBookingsActivity extends AppCompatActivity {

    private ListView bookingsListView;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_bookings);

        bookingsListView = findViewById(R.id.bookingsListView);
        dbHelper = new DatabaseHelper(this);

        ArrayList<String> bookings = new ArrayList<>();
        Cursor cursor = dbHelper.getAllBookings();

        if (cursor.moveToFirst()) {
            do {
                String room = cursor.getString(cursor.getColumnIndexOrThrow("room_name"));
                String price = cursor.getString(cursor.getColumnIndexOrThrow("price"));
                bookings.add(room + " - " + price);
            } while (cursor.moveToNext());
        }

        cursor.close();

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, bookings);
        bookingsListView.setAdapter(adapter);
    }
}
