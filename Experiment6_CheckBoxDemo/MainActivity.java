package com.example.experiment6_checkbox;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.widget.CheckBox;
import android.widget.Button;
import android.widget.Toast;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        CheckBox cbCoding = findViewById(R.id.cbCoding);
        CheckBox cbMusic = findViewById(R.id.cbMusic);
        CheckBox cbSports = findViewById(R.id.cbSports);
        CheckBox cbTravel = findViewById(R.id.cbTravel);
        Button btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(v -> {
            ArrayList<String> selectedHobbies = new ArrayList<>();
            if (cbCoding.isChecked()) selectedHobbies.add("Coding");
            if (cbMusic.isChecked()) selectedHobbies.add("Music");
            if (cbSports.isChecked()) selectedHobbies.add("Sports");
            if (cbTravel.isChecked()) selectedHobbies.add("Travel");

            if (selectedHobbies.isEmpty()) {
                Toast.makeText(this, "Please select at least one hobby!", Toast.LENGTH_SHORT).show();
            } else {
                String result = "Hobbies: " + String.join(", ", selectedHobbies);
                Toast.makeText(this, result, Toast.LENGTH_LONG).show();
            }
        });
    }
}