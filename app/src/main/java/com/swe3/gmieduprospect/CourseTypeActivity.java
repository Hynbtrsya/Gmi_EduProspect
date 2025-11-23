package com.swe3.gmieduprospect;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class CourseTypeActivity extends AppCompatActivity {

    Button btnDiploma, btnDegree, btnPreUni;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_type);

        // Toolbar setup
        Toolbar toolbar = findViewById(R.id.toolbarCourseType);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Offered Courses");
        }

        // Buttons
        btnDiploma = findViewById(R.id.btnDiploma);
        btnDegree = findViewById(R.id.btnDegree);
        btnPreUni = findViewById(R.id.btnPreUni);

        // Diploma -> DepartmentActivity
        btnDiploma.setOnClickListener(v -> {
            Intent intent = new Intent(CourseTypeActivity.this, DepartmentActivity.class);
            intent.putExtra("type", "Diploma");
            startActivity(intent);
        });

        // Degree (disabled)
        btnDegree.setEnabled(false);

        // Pre-Uni -> DepartmentActivity
        btnPreUni.setOnClickListener(v -> {
            Intent intent = new Intent(CourseTypeActivity.this, PreUniCoursesActivity.class);
            startActivity(intent);
        });

    }

    // Toolbar back button
    @Override
    public boolean onSupportNavigateUp() {
        finish(); // simply go back to MainActivity
        return true;
    }

    // Device back button
    @Override
    public void onBackPressed() {
        finish(); // same, just close activity
    }
}
