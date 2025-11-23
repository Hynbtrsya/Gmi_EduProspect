package com.swe3.gmieduprospect;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class InternationalInputActivity extends AppCompatActivity {

    Spinner spnMath, spnPhys, spnChem, spnEnglish;
    EditText etTOEFL;
    Button btnProceed;
    String[] grades = {"Choose your grade", "A+", "A", "A-", "B+", "B", "B-", "C+", "C", "C-", "D+", "D", "D-", "F"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_international_input);

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbarInternationalInput);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("International Student Input");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // Initialize Spinners and EditText
        spnMath = findViewById(R.id.spnMath);
        spnPhys = findViewById(R.id.spnPhys);
        spnChem = findViewById(R.id.spnChem);
        spnEnglish = findViewById(R.id.spnEnglish);
        etTOEFL = findViewById(R.id.edtToeflIelts);
        btnProceed = findViewById(R.id.btnInternationalProceed);

        // Set adapter for all spinners
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, grades);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        spnMath.setAdapter(adapter);
        spnPhys.setAdapter(adapter);
        spnChem.setAdapter(adapter);
        spnEnglish.setAdapter(adapter);

        // Button click listener
        btnProceed.setOnClickListener(v -> {
            Intent intent = new Intent(InternationalInputActivity.this, EligibilityResultActivity.class);

            // Pass scores to EligibilityResultActivity
            intent.putExtra("type", "international");
            intent.putExtra("math", spnMath.getSelectedItem().toString());
            intent.putExtra("phys", spnPhys.getSelectedItem().toString());
            intent.putExtra("chem", spnChem.getSelectedItem().toString());
            intent.putExtra("english", spnEnglish.getSelectedItem().toString());
            intent.putExtra("toefl", etTOEFL.getText().toString());

            startActivity(intent);
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
