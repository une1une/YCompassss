package com.ycompass.ycompasss;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Homepage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_homepage);

        Button btnCalc = findViewById(R.id.button7);
        Button btnToast = findViewById(R.id.button8);
        Button btnSignIn = findViewById(R.id.button9);


        btnCalc.setOnClickListener(v -> {
            startActivity(new Intent(Homepage.this, MainActivity.class));
        });


        btnSignIn.setOnClickListener(v -> {
            startActivity(new Intent(Homepage.this, SignInActivity.class));
        });


        btnToast.setOnClickListener(v -> {
            Toast.makeText(this, "onCreate()", Toast.LENGTH_SHORT).show();
            Toast.makeText(this, "onStart()", Toast.LENGTH_SHORT).show();
            Toast.makeText(this, "onResume()", Toast.LENGTH_SHORT).show();
            Toast.makeText(this, "onPause()", Toast.LENGTH_SHORT).show();
            Toast.makeText(this, "onStop()", Toast.LENGTH_SHORT).show();
            Toast.makeText(this, "onDestroy()", Toast.LENGTH_SHORT).show();
        });


        Intent intent = getIntent();
        if (intent.hasExtra(SignInActivity.EXTRA_MESSAGE)) {
            String fname = intent.getStringExtra(SignInActivity.EXTRA_MESSAGE);
            Toast.makeText(this, "Welcome to Google, " + fname + "!", Toast.LENGTH_LONG).show();
        }
    }
}