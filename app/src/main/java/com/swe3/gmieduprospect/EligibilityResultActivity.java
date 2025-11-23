package com.swe3.gmieduprospect;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class EligibilityResultActivity extends AppCompatActivity {

    TextView tvResult, tvCoursesLabel, tvCourses;
    Button btnApply;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_eligibility_result);

        Toolbar toolbar = findViewById(R.id.toolbarResult);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Eligibility Result");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        tvResult = findViewById(R.id.tvResult);
        tvCoursesLabel = findViewById(R.id.tvCoursesLabel);
        tvCourses = findViewById(R.id.tvCourses);
        btnApply = findViewById(R.id.btnApplyNow);

        tvCoursesLabel.setVisibility(View.GONE);
        tvCourses.setVisibility(View.GONE);
        btnApply.setVisibility(View.GONE);

        String type = getIntent().getStringExtra("type");

        if ("local".equals(type)) {
            handleLocalEligibility();
        } else if ("international".equals(type)) {
            handleInternationalEligibility();
        }
    }

    private void handleLocalEligibility() {
        // Get grades
        String math = getIntent().getStringExtra("math");
        String addMath = getIntent().getStringExtra("addMath");
        String phys = getIntent().getStringExtra("phys");
        String chem = getIntent().getStringExtra("chem");
        String english = getIntent().getStringExtra("english");
        String sejarah = getIntent().getStringExtra("sejarah");
        String bm = getIntent().getStringExtra("bm");
        String pi = getIntent().getStringExtra("pi");

        StringBuilder eligibleCourses = new StringBuilder();

        // Check GAPP
        if (isGradeSufficient(math, "A") && isGradeSufficient(addMath, "A") && isGradeSufficient(english, "A")) {
            eligibleCourses.append("- GAPP (Pre-University)\n");
        }

        // Check GUFP
        if (isGradeSufficient(math, "B") && isGradeSufficient(addMath, "B") && isGradeSufficient(phys, "B") &&
                isGradeSufficient(chem, "B") && isGradeSufficient(english, "B") &&
                isGradeSufficient(sejarah, "C") && isGradeSufficient(bm, "C") && isGradeSufficient(pi, "C")) {
            eligibleCourses.append("- GUFP (Pre-University)\n");
        }

        // Diploma Departments
        // Software/Computer
        if (isGradeSufficient(math, "B") && isGradeSufficient(addMath, "B") && isGradeSufficient(english, "B")) {
            eligibleCourses.append("- Diploma in Software Engineering\n")
                    .append("- Diploma in Cyber Security Technology\n")
                    .append("- Diploma in Creative Multimedia\n");
        }

        // Mechanical
        if (isGradeSufficient(math, "B") && isGradeSufficient(phys, "B") && isGradeSufficient(chem, "B")) {
            eligibleCourses.append("- Diploma of Mechatronics Engineering Technology\n")
                    .append("- Diploma of Mechanical Engineering Technology\n");
        }

        // Electrical
        if (isGradeSufficient(math, "B") && isGradeSufficient(phys, "B") && isGradeSufficient(chem, "B")) {
            eligibleCourses.append("- Diploma of Electronics Engineering Technology (Computer)\n")
                    .append("- Autotronic Engineering Technology\n")
                    .append("- Diploma of Mechatronics Engineering Technology\n");
        }

        displayResult(eligibleCourses);
    }

    private void handleInternationalEligibility() {
        // Get grades and TOEFL
        String math = getIntent().getStringExtra("math");
        String phys = getIntent().getStringExtra("phys");
        String chem = getIntent().getStringExtra("chem");
        String english = getIntent().getStringExtra("english");
        String toeflStr = getIntent().getStringExtra("toefl");

        int toeflScore = 0;
        try { toeflScore = Integer.parseInt(toeflStr); } catch (Exception e) { }

        StringBuilder eligibleCourses = new StringBuilder();

        // Software/Computer
        if (isGradeSufficient(math, "B") && isGradeSufficient(phys, "B") && isGradeSufficient(chem, "B") && toeflScore >= 500) {
            eligibleCourses.append("- Diploma in Software Engineering\n")
                    .append("- Diploma in Cyber Security Technology\n")
                    .append("- Diploma in Creative Multimedia\n");
        }

        // Mechanical
        if (isGradeSufficient(math, "B") && isGradeSufficient(phys, "B") && isGradeSufficient(chem, "B") && toeflScore >= 500) {
            eligibleCourses.append("- Diploma of Mechatronics Engineering Technology\n")
                    .append("- Diploma of Mechanical Engineering Technology\n");
        }

        // Electrical
        if (isGradeSufficient(math, "B") && isGradeSufficient(phys, "B") && isGradeSufficient(chem, "B") && toeflScore >= 500) {
            eligibleCourses.append("- Diploma of Electronics Engineering Technology (Computer)\n")
                    .append("- Autotronic Engineering Technology\n")
                    .append("- Diploma of Mechatronics Engineering Technology\n");
        }

        displayResult(eligibleCourses);
    }

    private void displayResult(StringBuilder eligibleCourses) {
        if (eligibleCourses.length() > 0) {
            tvResult.setText("Congratulations! You are eligible.");
            tvCoursesLabel.setVisibility(View.VISIBLE);
            tvCourses.setVisibility(View.VISIBLE);
            tvCoursesLabel.setText("Courses you are eligible for:");
            tvCourses.setText(eligibleCourses.toString());

            btnApply.setVisibility(View.VISIBLE);
            btnApply.setOnClickListener(v -> openApplyURL());
        } else {
            tvResult.setText("Sorry, you are not eligible.");
        }
    }

    private boolean isGradeSufficient(String grade, String minimum) {
        String[] order = {"A+", "A", "A-", "B+", "B", "B-", "C+", "C", "C-", "D+", "D", "D-", "F"};
        int gradeIndex = indexOf(order, grade);
        int minIndex = indexOf(order, minimum);
        return gradeIndex != -1 && minIndex != -1 && gradeIndex <= minIndex; // lower index = better grade
    }

    private int indexOf(String[] arr, String val) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equalsIgnoreCase(val)) return i;
        }
        return -1;
    }

    private void openApplyURL() {
        String url = "https://gmi.vialing.com/oa/login";
        Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        startActivity(browserIntent);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    @Override
    public void onBackPressed() {
        finish();
    }
}
