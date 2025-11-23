package com.swe3.gmieduprospect;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.card.MaterialCardView;

public class PreUniCoursesActivity extends AppCompatActivity {

    MaterialCardView cardGAPP, cardGUFP;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_preuni_courses);

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbarPreUni);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Pre-University Courses");
        }

        // CardViews
        cardGAPP = findViewById(R.id.cardGAPP);
        cardGUFP = findViewById(R.id.cardGUFP);

        cardGAPP.setOnClickListener(v -> {
            Intent intent = new Intent(PreUniCoursesActivity.this, GAPPActivity.class);
            startActivity(intent);
        });

        cardGUFP.setOnClickListener(v -> {
            Intent intent = new Intent(PreUniCoursesActivity.this, GUFPActivity.class);
            startActivity(intent);
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
