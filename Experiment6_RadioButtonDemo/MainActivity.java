package com.example.experiment6_radiobuttondemo;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.RadioGroup;
import android.widget.RadioButton;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        RadioGroup group = findViewById(R.id.radioGroup);
        Button btn = findViewById(R.id.btnCheck);

        btn.setOnClickListener(v -> {
            int id = group.getCheckedRadioButtonId();
            RadioButton rb = findViewById(id);

            if (rb != null) {
                Toast.makeText(this, rb.getText(), Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Nothing selected", Toast.LENGTH_SHORT).show();
            }
        });
    }
}