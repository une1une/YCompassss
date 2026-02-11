package com.ycompass.ycompasss;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText prelim,midterm,prefinal,finals;
    private Button compute, clear;
    private TextView average, status;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        prelim = (EditText) findViewById(R.id.editTextText);
        midterm = (EditText) findViewById(R.id.editTextText2);
        prefinal = (EditText) findViewById(R.id.editTextText3);
        finals = (EditText) findViewById(R.id.editTextText4);

        compute = (Button) findViewById(R.id.button);
        clear =  (Button) findViewById(R.id.button2);

        status = (TextView) findViewById(R.id.textView3);
        average = (TextView) findViewById(R.id.textView);

        compute.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double p = Double.parseDouble(prelim.getText().toString());
                double m = Double.parseDouble(midterm.getText().toString());
                double pr = Double.parseDouble(prefinal.getText().toString());
                double f = Double.parseDouble(finals.getText().toString());
                double totalGrade = (p * 0.20) + (m * 0.20) + (pr * 0.20) + (f * 0.40);
                String result = (totalGrade >= 60) ? "Passed" : "Failed";
                average.setText(String.valueOf(totalGrade));
                status.setText(result);
            }
        });
        clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prelim.setText("");
                midterm.setText("");
                prefinal.setText("");
                finals.setText("");
                average.setText("0.0");
            }
        });


    }
}