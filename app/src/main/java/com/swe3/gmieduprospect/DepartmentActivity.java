package com.swe3.gmieduprospect;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class DepartmentActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_departments);

        // ---------------------------
        // Toolbar Setup
        // ---------------------------
        Toolbar toolbar = findViewById(R.id.toolbarDepartment);
        setSupportActionBar(toolbar);

        // Enable back arrow
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Set dynamic title based on the type (e.g., Diploma, Certificate)
        String type = getIntent().getStringExtra("type");
        if (type != null) {
            getSupportActionBar().setTitle(type + " Departments");
        } else {
            getSupportActionBar().setTitle("Departments");
        }

        // ---------------------------
        // Buttons
        // ---------------------------
        Button btnComp = findViewById(R.id.btnCompDept);
        Button btnElec = findViewById(R.id.btnElecEngDept);
        Button btnMech = findViewById(R.id.btnMechEngDept);

        btnComp.setOnClickListener(v -> openCourses("Computer & Information Department"));
        btnElec.setOnClickListener(v -> openCourses("Electrical Engineering Department"));
        btnMech.setOnClickListener(v -> openCourses("Mechanical Engineering Department"));
    }

    // Open CoursesActivity and pass the department name
    private void openCourses(String department) {
        Intent intent = new Intent(DepartmentActivity.this, CoursesActivity.class);
        intent.putExtra("department", department);
        startActivity(intent);
    }

    // Handle toolbar back button
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed(); // go back to previous activity
        return true;
    }
}
