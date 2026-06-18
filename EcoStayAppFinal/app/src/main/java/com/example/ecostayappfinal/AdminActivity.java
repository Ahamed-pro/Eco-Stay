package com.example.ecostayappfinal;

import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class AdminActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private ListView userMessagesListView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        dbHelper = new DatabaseHelper(this);
        userMessagesListView = findViewById(R.id.userMessagesListView); // Replace with your actual ListView ID


        List<ContactMessage> contactMessages = dbHelper.getAllMessages();

        MessageAdapter messageAdapter = new MessageAdapter(this, contactMessages);
        userMessagesListView.setAdapter(messageAdapter);
    }
}
