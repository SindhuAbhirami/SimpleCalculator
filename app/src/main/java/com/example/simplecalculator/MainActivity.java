package com.example.simplecalculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Declare our UI components
    EditText input1, input2;
    Button btnAdd, btnSub, btnMul, btnDiv;
    TextView resultDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Link the Java variables to the XML IDs
        input1 = findViewById(R.id.input1);
        input2 = findViewById(R.id.input2);
        btnAdd = findViewById(R.id.btnAdd);
        btnSub = findViewById(R.id.btnSub);
        btnMul = findViewById(R.id.btnMul);
        btnDiv = findViewById(R.id.btnDiv);
        resultDisplay = findViewById(R.id.resultDisplay);

        // 2. Set click listeners for the buttons
        btnAdd.setOnClickListener(v -> doMath('+'));
        btnSub.setOnClickListener(v -> doMath('-'));
        btnMul.setOnClickListener(v -> doMath('*'));
        btnDiv.setOnClickListener(v -> doMath('/'));
    }

    // 3. The Math Logic
    private void doMath(char operator) {
        String s1 = input1.getText().toString();
        String s2 = input2.getText().toString();

        // Check if boxes are empty
        if (s1.isEmpty() || s2.isEmpty()) {
            Toast.makeText(this, "Please enter numbers!", Toast.LENGTH_SHORT).show();
            return;
        }

        double num1 = Double.parseDouble(s1);
        double num2 = Double.parseDouble(s2);
        double result = 0;

        if (operator == '+') result = num1 + num2;
        else if (operator == '-') result = num1 - num2;
        else if (operator == '*') result = num1 * num2;
        else if (operator == '/') {
            if (num2 != 0) result = num1 / num2;
            else {
                Toast.makeText(this, "Cannot divide by zero!", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        // Show the result on the screen
        resultDisplay.setText("Result: " + result);
    }
}