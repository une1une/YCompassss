package com.ycompass.ycompasss;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toast.makeText(this, "onCreate()", Toast.LENGTH_SHORT).show();


        EditText prelim = findViewById(R.id.editTextText);
        EditText midterm = findViewById(R.id.editTextText2);
        EditText prefinal = findViewById(R.id.editTextText3);
        EditText finals = findViewById(R.id.editTextText4);
        Button compute = findViewById(R.id.button);
        Button clear = findViewById(R.id.button2);
        TextView average = findViewById(R.id.textView);
        TextView status = findViewById(R.id.textView3);

        compute.setOnClickListener(v -> {
            try {
                double p = Double.parseDouble(prelim.getText().toString());
                double m = Double.parseDouble(midterm.getText().toString());
                double pr = Double.parseDouble(prefinal.getText().toString());
                double f = Double.parseDouble(finals.getText().toString());

                double total = (p * 0.2) + (m * 0.2) + (pr * 0.2) + (f * 0.4);
                average.setText(String.format("%.2f", total));
                status.setText(total >= 60 ? "Passed" : "Failed");
            } catch (Exception e) {
                Toast.makeText(this, "Please fill all grade boxes!", Toast.LENGTH_SHORT).show();
            }
        });

        clear.setOnClickListener(v -> {
            prelim.setText("");
            midterm.setText("");
            prefinal.setText("");
            finals.setText("");
            average.setText("0.0");
            status.setText("");
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        Toast.makeText(this, "onStart()", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        Toast.makeText(this, "onResume()", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onPause() {
        super.onPause();
        Toast.makeText(this, "onPause()", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onStop() {
        super.onStop();
        Toast.makeText(this, "onStop()", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Toast.makeText(this, "onRestart()", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Toast.makeText(this, "onDestroy()", Toast.LENGTH_SHORT).show();
    }
}