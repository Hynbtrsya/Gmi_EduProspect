package com.swe3.gmieduprospect;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.card.MaterialCardView;

public class MainActivity extends AppCompatActivity {

    private MaterialCardView cardCourses, cardEligibility, cardEnquiry;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Toolbar setup
        Toolbar toolbar = findViewById(R.id.myToolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(false); // remove back button
            getSupportActionBar().setTitle("GMi EduProspect");
        }

        // Initialize cards
        cardCourses = findViewById(R.id.cardCourses);
        cardEligibility = findViewById(R.id.cardEligibility);
        cardEnquiry = findViewById(R.id.cardEnquiry);

        // Set click listeners with animation
        setCardClickListener(cardCourses, CourseTypeActivity.class);
        setCardClickListener(cardEligibility, EligibilityActivity.class);
        setCardClickListener(cardEnquiry, EnquiryActivity.class);
    }

    // Helper method for smooth click + scale animation
    private void setCardClickListener(MaterialCardView card, Class<?> targetActivity) {
        card.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        card.animate().scaleX(0.97f).scaleY(0.97f).setDuration(100).start();
                        break;
                    case MotionEvent.ACTION_UP:
                    case MotionEvent.ACTION_CANCEL:
                        card.animate().scaleX(1f).scaleY(1f).setDuration(100).start();
                        break;
                }
                return false; // let click event still trigger
            }
        });

        card.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, targetActivity);
            startActivity(intent);
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        });
    }
}
