package com.example.implicitintent;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnCamera, btnMap, btnCallSanika, btnCall, btnFile, btnMsg;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnCamera = findViewById(R.id.button);
        btnMap = findViewById(R.id.button2);
        btnCallSanika = findViewById(R.id.button3);
        btnCall = findViewById(R.id.button4);
        btnFile= findViewById(R.id.button5);
        btnMsg= findViewById(R.id.button6);


        btnCamera.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent i = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                startActivity(i);
            }
        });


        btnMap.setOnClickListener(v -> {

            Intent i = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("geo:16.732322,74.240035"));

            startActivity(i);
        });


        btnCallSanika.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent i = new Intent(Intent.ACTION_DIAL,Uri.parse("tel:7499942232"));
                startActivity(i);
            }
        });


        btnCall.setOnClickListener(v -> {

            Intent intent = new Intent(Intent.ACTION_PICK);
            intent.setType(android.provider.ContactsContract.CommonDataKinds.Phone.CONTENT_TYPE);
            startActivity(intent);
        });


        btnFile.setOnClickListener(v -> {

            Intent intent = new Intent(Intent.ACTION_PICK);
            intent.setType("*/*");
            startActivity(intent);

        });

        btnMsg.setOnClickListener(v -> {

            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("smsto:7499942232"));
            startActivity(intent);

        });

    }
}
