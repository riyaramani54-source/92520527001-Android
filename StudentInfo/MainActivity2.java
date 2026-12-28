package com.rr;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.TextView;
import android.widget.Button;

public class MainActivity2 extends Activity {

    TextView studentNameText;
    Button backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        studentNameText = findViewById(R.id.studentNameText);
        backButton = findViewById(R.id.backButton);

        // Get selected student name
        Intent intent = getIntent();

        String name = intent.getStringExtra("studentName");

        studentNameText.setText("Selected Student: " + name);

        // Back button event
        backButton.setOnClickListener(v -> {
            finish();
        });
    }
}
