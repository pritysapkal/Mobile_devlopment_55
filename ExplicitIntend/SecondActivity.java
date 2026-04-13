package com.example.explicit_intend;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        // Retrieve the data passed from MainActivity
        String message = getIntent().getStringExtra("MESSAGE_KEY");

        // Display the data
        TextView tvReceivedMessage = findViewById(R.id.tvReceivedMessage);
        if (message != null && !message.isEmpty()) {
            tvReceivedMessage.setText(message);
        } else {
            tvReceivedMessage.setText("No message received");
        }
    }

    // Method called by the Back button's onClick attribute in XML
    public void onBackClick(View v) {
        finish(); // Close this activity and return to the previous one
    }
}
