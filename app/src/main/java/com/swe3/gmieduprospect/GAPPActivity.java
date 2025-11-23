package com.swe3.gmieduprospect;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class GAPPActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gapp);

        Toolbar toolbar = findViewById(R.id.toolbarGAPP);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("GAPP Programme");

        Button btnApply = findViewById(R.id.btnApplyNow);
        btnApply.setOnClickListener(v -> startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.mara.gov.my/"))));
    }

    @Override
    public boolean onSupportNavigateUp() { onBackPressed(); return true; }
}
