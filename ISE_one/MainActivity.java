package com.example.registartionpage;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText e1, e2, e3, e4;
    Button b1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        e1 = findViewById(R.id.nameInput);
        e2 = findViewById(R.id.phoneInput);
        e3 = findViewById(R.id.emailInput);
        e4 = findViewById(R.id.addressInput);
        b1 = findViewById(R.id.submitBtn);

        b1.setOnClickListener(view -> {

            String name = e1.getText().toString();
            String phone = e2.getText().toString();

            Intent intent = new Intent();
            intent.setClassName(
                    "com.example.listpage",
                    "com.example.listpage.MainActivity"
            );

            intent.putExtra("name", name);
            intent.putExtra("phoneno", phone);

            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        e1.setText("");
        e2.setText("");
        e3.setText("");
        e4.setText("");
    }
}