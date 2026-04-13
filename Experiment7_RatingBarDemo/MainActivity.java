package com.example.experiment7_ratingbardemo;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.RatingBar;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        RatingBar ratingBar = findViewById(R.id.ratingBar);
        Button btn = findViewById(R.id.btnSubmit);
        TextView feedbackText = findViewById(R.id.feedbackText);

        // Real-time feedback listener
        ratingBar.setOnRatingBarChangeListener((ratingBar1, rating, fromUser) -> {
            updateFeedbackText(rating, feedbackText);
        });

        btn.setOnClickListener(v -> {
            float rating = ratingBar.getRating();
            if (rating == 0) {
                Toast.makeText(this, "Please select at least 1 star!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Thank you for your " + rating + " star rating!", Toast.LENGTH_LONG).show();
            }
        });
    }

    private void updateFeedbackText(float rating, TextView feedbackText) {
        if (rating == 1) {
            feedbackText.setText("Poor 😟");
            feedbackText.setTextColor(ContextCompat.getColor(this, R.color.poorRating));
        } else if (rating == 2) {
            feedbackText.setText("Fair 😐");
            feedbackText.setTextColor(ContextCompat.getColor(this, R.color.black));
        } else if (rating == 3) {
            feedbackText.setText("Good 🙂");
            feedbackText.setTextColor(ContextCompat.getColor(this, R.color.black));
        } else if (rating == 4) {
            feedbackText.setText("Very Good 😊");
            feedbackText.setTextColor(ContextCompat.getColor(this, R.color.goodRating));
        } else if (rating == 5) {
            feedbackText.setText("Excellent! 🤩");
            feedbackText.setTextColor(ContextCompat.getColor(this, R.color.goodRating));
        } else {
            feedbackText.setText("Select Stars");
            feedbackText.setTextColor(ContextCompat.getColor(this, R.color.black));
        }
    }
}