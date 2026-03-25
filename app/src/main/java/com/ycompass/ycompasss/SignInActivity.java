package com.ycompass.ycompasss;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class SignInActivity extends AppCompatActivity {


    public static final String EXTRA_MESSAGE = "com.example.registration.MESSAGE";
    private EditText firstName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);


        firstName = findViewById(R.id.first_name);
        Button btnCreate = findViewById(R.id.button4);


        btnCreate.setOnClickListener(v -> {
            String fName = firstName.getText().toString();
            Intent intent = new Intent(SignInActivity.this, Homepage.class);
            intent.putExtra(EXTRA_MESSAGE, fName);
            startActivity(intent);
        });
    }
}