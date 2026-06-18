package com.example.ecostayappfinal;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button buttonBookRoom, buttonViewBookings, buttonContactUs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        buttonBookRoom = findViewById(R.id.buttonBookRoom);
        buttonViewBookings = findViewById(R.id.buttonViewBookings);
        buttonContactUs = findViewById(R.id.buttonContactUs);


        buttonBookRoom.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, BookRoomActivity.class);
            startActivity(intent);
        });


        buttonViewBookings.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MyBookingsActivity.class);
            startActivity(intent);
        });


        buttonContactUs.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ContactUsActivity.class);
            startActivity(intent);
        });
    }
}
