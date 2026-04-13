package com.example.experiment7_progressbar;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.os.Handler;
import android.widget.ProgressBar;
import android.widget.Button;
import android.widget.TextView;
import android.os.Looper;

public class MainActivity extends AppCompatActivity {

    private int progressStatus = 0;
    private Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ProgressBar progressBar = findViewById(R.id.progressBar);
        Button btnStart = findViewById(R.id.btnStart);
        TextView percentageLabel = findViewById(R.id.percentageLabel);
        TextView statusLabel = findViewById(R.id.statusLabel);

        btnStart.setOnClickListener(v -> {
            progressStatus = 0;
            btnStart.setEnabled(false);
            statusLabel.setText("Processing...");
            
            new Thread(() -> {
                while (progressStatus < 100) {
                    progressStatus += 1;
                    // Update the progress bar and percentage label
                    handler.post(() -> {
                        progressBar.setProgress(progressStatus);
                        percentageLabel.setText(progressStatus + "%");
                        if (progressStatus == 100) {
                            statusLabel.setText("Task Complete!");
                            btnStart.setEnabled(true);
                        }
                    });
                    try {
                        // Sleep for 50 milliseconds to simulate process delay
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }).start();
        });
    }
}