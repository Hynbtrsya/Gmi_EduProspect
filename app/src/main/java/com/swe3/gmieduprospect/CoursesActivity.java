package com.swe3.gmieduprospect;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.content.res.ColorStateList;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class CoursesActivity extends AppCompatActivity {

    LinearLayout coursesLayout;
    TextView txtDepartment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_courses);

        // toolbar + back
        Toolbar toolbar = findViewById(R.id.myToolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Courses");

        coursesLayout = findViewById(R.id.coursesLayout);
        txtDepartment = findViewById(R.id.txtDepartment);

        String department = getIntent().getStringExtra("department");
        if (department == null) department = "Department";
        txtDepartment.setText(department);

        addCourses(department);
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    private void addCourses(String department) {
        if (department.equals("Computer & Information Department")) {
            addCourseButton("Diploma in Software Engineering", "https://www.gmi.edu.my/computer-and-information/software-engineering/");
            addCourseButton("Diploma in Cyber Security Technology", "https://www.gmi.edu.my/computer-and-information/cyber-security-technology/");
            addCourseButton("Diploma in Creative Multimedia", "https://www.gmi.edu.my/computer-and-information/creative-multimedia/");
        } else if (department.equals("Electrical Engineering Department")) {
            addCourseButton("Diploma of Mechatronics Engineering Technology", "https://www.gmi.edu.my/electrical-engineering/mechatronics/");
            addCourseButton("Diploma of Electronics Engineering Technology (Computer)", "https://www.gmi.edu.my/electrical-engineering/electric-information-technology/");
            addCourseButton("Autotronic Engineering Technology", "https://www.gmi.edu.my/electrical-engineering/autotronics-engineering-technology/");
        } else if (department.equals("Mechanical Engineering Department")) {
            addCourseButton("Diploma in Engineering Technology (Industrial Design)", "https://www.gmi.edu.my/mechanical-engineering/industrial-design-2/");
            addCourseButton("Diploma of Mechanical Engineering Technology (Manufacturing)", "https://www.gmi.edu.my/mechanical-engineering/manufacturing-system/");
            addCourseButton("Diploma in Innovative Product Design Engineering Technology", "https://www.gmi.edu.my/mechanical-engineering/innovative-product-design/");
        } else if (department.equals("Pre-University Programmes")) {
            addCourseButton("German A-Level Preparatory Programme (GAPP)", "internal_gapp");
            addCourseButton("GMI-UTP Foundation Programme (GUFP)", "internal_gufp");
        }
    }

    private void addCourseButton(String courseName, String link) {
        Button button = new Button(this);
        button.setText(courseName);
        button.setAllCaps(false);
        button.setTextColor(getResources().getColor(android.R.color.white));

        // tint
        button.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.colorPrimary)));

        button.setOnClickListener(v -> {
            if ("internal_gapp".equals(link)) {
                startActivity(new Intent(CoursesActivity.this, GAPPActivity.class));
            } else if ("internal_gufp".equals(link)) {
                startActivity(new Intent(CoursesActivity.this, GUFPActivity.class));
            } else {
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(link)));
            }
        });

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(0, 12, 0, 0);
        coursesLayout.addView(button, params);
    }
}
