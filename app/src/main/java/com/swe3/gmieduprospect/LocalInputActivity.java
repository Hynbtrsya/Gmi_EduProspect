package com.swe3.gmieduprospect;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.AdapterView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class LocalInputActivity extends AppCompatActivity {

    Spinner spnMath, spnAddMath, spnBio, spnChem, spnPhys, spnEnglish, spnSejarah, spnBM, spnPI;
    Button btnCheck;
    String[] grades = {"Choose your grade", "A+", "A", "A-", "B+", "B", "B-", "C+", "C", "C-", "D+", "D", "D-", "F"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_local_input);

        Toolbar toolbar = findViewById(R.id.toolbarLocalInput);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Local Student Input");

        // Initialize spinners
        spnMath = findViewById(R.id.spnMath);
        spnAddMath = findViewById(R.id.spnAddMath);
        spnBio = findViewById(R.id.spnBio);
        spnChem = findViewById(R.id.spnChem);
        spnPhys = findViewById(R.id.spnPhys);
        spnEnglish = findViewById(R.id.spnEnglish);
        spnSejarah = findViewById(R.id.spnSejarah);
        spnBM = findViewById(R.id.spnBM);
        spnPI = findViewById(R.id.spnPendidikanIslam);

        // Adapter for all spinners
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, grades);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        spnMath.setAdapter(adapter);
        spnAddMath.setAdapter(adapter);
        spnBio.setAdapter(adapter);
        spnChem.setAdapter(adapter);
        spnPhys.setAdapter(adapter);
        spnEnglish.setAdapter(adapter);
        spnSejarah.setAdapter(adapter);
        spnBM.setAdapter(adapter);
        spnPI.setAdapter(adapter);

        btnCheck = findViewById(R.id.btnCheckEligibility);
        btnCheck.setEnabled(false); // disable button initially

        // Listener to check if all selected
        AdapterView.OnItemSelectedListener listener = new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                checkAllSelected();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        };

        spnMath.setOnItemSelectedListener(listener);
        spnAddMath.setOnItemSelectedListener(listener);
        spnBio.setOnItemSelectedListener(listener);
        spnChem.setOnItemSelectedListener(listener);
        spnPhys.setOnItemSelectedListener(listener);
        spnEnglish.setOnItemSelectedListener(listener);
        spnSejarah.setOnItemSelectedListener(listener);
        spnBM.setOnItemSelectedListener(listener);
        spnPI.setOnItemSelectedListener(listener);

        btnCheck.setOnClickListener(v -> {
            Intent intent = new Intent(LocalInputActivity.this, EligibilityResultActivity.class);
            intent.putExtra("math", spnMath.getSelectedItem().toString());
            intent.putExtra("addMath", spnAddMath.getSelectedItem().toString());
            intent.putExtra("bio", spnBio.getSelectedItem().toString());
            intent.putExtra("chem", spnChem.getSelectedItem().toString());
            intent.putExtra("phys", spnPhys.getSelectedItem().toString());
            intent.putExtra("english", spnEnglish.getSelectedItem().toString());
            intent.putExtra("sejarah", spnSejarah.getSelectedItem().toString());
            intent.putExtra("bm", spnBM.getSelectedItem().toString());
            intent.putExtra("pi", spnPI.getSelectedItem().toString());
            intent.putExtra("type", "local");
            startActivity(intent);
        });
    }

    private void checkAllSelected() {
        boolean allSelected =
                !spnMath.getSelectedItem().toString().equals("Choose your grade") &&
                        !spnAddMath.getSelectedItem().toString().equals("Choose your grade") &&
                        !spnBio.getSelectedItem().toString().equals("Choose your grade") &&
                        !spnChem.getSelectedItem().toString().equals("Choose your grade") &&
                        !spnPhys.getSelectedItem().toString().equals("Choose your grade") &&
                        !spnEnglish.getSelectedItem().toString().equals("Choose your grade") &&
                        !spnSejarah.getSelectedItem().toString().equals("Choose your grade") &&
                        !spnBM.getSelectedItem().toString().equals("Choose your grade") &&
                        !spnPI.getSelectedItem().toString().equals("Choose your grade");

        btnCheck.setEnabled(allSelected);
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
