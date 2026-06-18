package com.example.ecostayappfinal;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class BookRoomActivity extends AppCompatActivity {

    private RecyclerView roomRecyclerView;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_room);

        roomRecyclerView = findViewById(R.id.roomRecyclerView);
        dbHelper = new DatabaseHelper(this);

        // Dummy rooms
        List<Room> roomList = new ArrayList<>();
        roomList.add(new Room("Deluxe Room", "$120 / night", "Spacious room with king-size bed and balcony view."));
        roomList.add(new Room("Standard Room", "$80 / night", "Cozy room with queen-size bed."));
        roomList.add(new Room("Suite", "$200 / night", "Luxury suite with living area and premium amenities."));
        roomList.add(new Room("Family Room", "$150 / night", "Large room suitable for families with kids."));

        RoomAdapter adapter = new RoomAdapter(this, roomList, dbHelper);
        roomRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        roomRecyclerView.setAdapter(adapter);
    }
}
