package com.swe3.gmieduprospect;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.card.MaterialCardView;

public class EligibilityActivity extends AppCompatActivity {

    MaterialCardView cardLocalStudent, cardInternationalStudent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_eligibility);

        // Toolbar setup
        Toolbar toolbar = findViewById(R.id.toolbarEligibility);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Eligibility Checker");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // Cards
        cardLocalStudent = findViewById(R.id.cardLocalStudent);
        cardInternationalStudent = findViewById(R.id.cardInternationalStudent);

        // Card click listeners
        cardLocalStudent.setOnClickListener(v -> startActivity(
                new Intent(EligibilityActivity.this, LocalInputActivity.class)));

        cardInternationalStudent.setOnClickListener(v -> startActivity(
                new Intent(EligibilityActivity.this, InternationalInputActivity.class)));
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish(); // simply close this activity
        return true;
    }

    @Override
    public void onBackPressed() {
        finish(); // return to previous activity
    }
}
