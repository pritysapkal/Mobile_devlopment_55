package com.example.backimg ;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

public class MainActivity extends AppCompatActivity {

    Button btn1, btn2, btn3;
    ConstraintLayout main;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect layout
        main = findViewById(R.id.main);

        // Connect buttons
        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);

        // Button 1 → Image 1
        btn1.setOnClickListener(v -> {
            main.setBackgroundResource(R.drawable.bg1);
        });

        // Button 2 → Image 2
        btn2.setOnClickListener(v -> {
            main.setBackgroundResource(R.drawable.bg2);
        });

        // Button 3 → Image 3
        btn3.setOnClickListener(v -> {
            main.setBackgroundResource(R.drawable.bg3);
        });
    }
}
