package com.example.experiment6_toggledemo;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.ToggleButton;
import android.widget.TextView;
import android.view.View;
import android.widget.Toast;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ToggleButton toggle = findViewById(R.id.toggleButton);
        TextView statusText = findViewById(R.id.statusText);
        View statusIndicator = findViewById(R.id.statusIndicator);

        toggle.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                // ON State
                statusText.setText("Currently: ON");
                statusText.setTextColor(ContextCompat.getColor(this, R.color.onColor));
                statusIndicator.setBackgroundTintList(android.content.res.ColorStateList.valueOf(ContextCompat.getColor(this, R.color.onColor)));
                toggle.setBackgroundTintList(android.content.res.ColorStateList.valueOf(ContextCompat.getColor(this, R.color.onColor)));
                Toast.makeText(this, "Power ON", Toast.LENGTH_SHORT).show();
            } else {
                // OFF State
                statusText.setText("Currently: OFF");
                statusText.setTextColor(ContextCompat.getColor(this, R.color.offColor));
                statusIndicator.setBackgroundTintList(android.content.res.ColorStateList.valueOf(ContextCompat.getColor(this, R.color.offColor)));
                toggle.setBackgroundTintList(android.content.res.ColorStateList.valueOf(ContextCompat.getColor(this, R.color.offColor)));
                Toast.makeText(this, "Power OFF", Toast.LENGTH_SHORT).show();
            }
        });
    }
}