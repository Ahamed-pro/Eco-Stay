package com.example.ecostayappfinal;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ContactUsActivity extends AppCompatActivity {

    private EditText editTextName, editTextEmail, editTextMessage;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_us);  // Ensure this layout exists

        // Initialize views
        editTextName = findViewById(R.id.editTextName);
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextMessage = findViewById(R.id.editTextMessage);

        dbHelper = new DatabaseHelper(this);
    }

    public void submitContactMessage(View view) {
        String name = editTextName.getText().toString().trim();
        String email = editTextEmail.getText().toString().trim();
        String message = editTextMessage.getText().toString().trim();

        // Validate inputs
        if (name.isEmpty() || email.isEmpty() || message.isEmpty()) {
            Toast.makeText(this, "All fields must be filled", Toast.LENGTH_SHORT).show();
            return;
        }


        if (dbHelper.saveContactMessage(name, email, message)) {
            Toast.makeText(this, "Message sent successfully!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Failed to send the message. Try again.", Toast.LENGTH_SHORT).show();
        }
    }
}
