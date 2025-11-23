package com.swe3.gmieduprospect;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class GUFPActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gufp);

        Toolbar toolbar = findViewById(R.id.toolbarGUFP);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("GUFP Programme");

        Button btnApply = findViewById(R.id.btnApplyNowGUFP);
        btnApply.setOnClickListener(v -> startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://gmi.vialing.com/oa/register"))));
    }

    @Override
    public boolean onSupportNavigateUp() { onBackPressed(); return true; }
}
