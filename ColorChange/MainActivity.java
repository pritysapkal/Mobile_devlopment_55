package com.example.colorchange;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

public class MainActivity extends AppCompatActivity {

    Button button1, button2, button3;
    ConstraintLayout main;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect layout and buttons
        main = findViewById(R.id.main);

        button1 = findViewById(R.id.button);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);

        button1.setOnClickListener(v -> {
            main.setBackgroundColor(Color.parseColor("#FFC0CB")); // Pink
        });

        button2.setOnClickListener(v -> {
            main.setBackgroundColor(Color.parseColor("#ADD8E6")); // Light Blue
        });

        button3.setOnClickListener(v -> {
            main.setBackgroundColor(Color.parseColor("#A52A2A")); // Brown
        });
    }
}
