package com.example.scientificcalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText display;
    private double firstValue = Double.NaN;
    private double secondValue;
    private String currentAction;

    private static final String ADDITION = "+";
    private static final String SUBTRACTION = "-";
    private static final String MULTIPLICATION = "*";
    private static final String DIVISION = "/";
    private static final String POWER = "^";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Bind the display screen
        display = findViewById(R.id.display);

        // Create a universal listener for all number buttons
        View.OnClickListener numListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button b = (Button) v;
                if (display != null) {
                    display.append(b.getText().toString());
                }
            }
        };

        // Link numbers manually to avoid looping errors
        int[] numIds = {R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9, R.id.btnDot};
        for (int id : numIds) {
            View view = findViewById(id);
            if (view != null) {
                view.setOnClickListener(numListener);
            }
        }

        // Link operators
        setOpListener(R.id.btnAdd, ADDITION);
        setOpListener(R.id.btnSub, SUBTRACTION);
        setOpListener(R.id.btnMul, MULTIPLICATION);
        setOpListener(R.id.btnDiv, DIVISION);
        setOpListener(R.id.btnPow, POWER);

        // Link Scientific Operations safely
        setScientificListener(R.id.btnSin, "sin");
        setScientificListener(R.id.btnCos, "cos");
        setScientificListener(R.id.btnTan, "tan");
        setScientificListener(R.id.btnLog, "log");
        setScientificListener(R.id.btnSqrt, "sqrt");

        // Clear button
        View clearBtn = findViewById(R.id.btnClear);
        if (clearBtn != null) {
            clearBtn.setOnClickListener(v -> {
                display.setText("");
                firstValue = Double.NaN;
            });
        }

        // Equal button
        View equalBtn = findViewById(R.id.btnEqual);
        if (equalBtn != null) {
            equalBtn.setOnClickListener(v -> calculateResult());
        }
    }

    private void setOpListener(int id, final String action) {
        View view = findViewById(id);
        if (view != null) {
            view.setOnClickListener(v -> {
                if (!display.getText().toString().isEmpty()) {
                    firstValue = Double.parseDouble(display.getText().toString());
                    currentAction = action;
                    display.setText("");
                }
            });
        }
    }

    private void setScientificListener(int id, final String type) {
        View view = findViewById(id);
        if (view != null) {
            view.setOnClickListener(v -> {
                if (!display.getText().toString().isEmpty()) {
                    double val = Double.parseDouble(display.getText().toString());
                    if (type.equals("sin")) display.setText(String.valueOf(Math.sin(Math.toRadians(val))));
                    else if (type.equals("cos")) display.setText(String.valueOf(Math.cos(Math.toRadians(val))));
                    else if (type.equals("tan")) display.setText(String.valueOf(Math.tan(Math.toRadians(val))));
                    else if (type.equals("log")) {
                        if (val > 0) display.setText(String.valueOf(Math.log10(val)));
                        else display.setText("Invalid Input");
                    } else if (type.equals("sqrt")) {
                        if (val >= 0) display.setText(String.valueOf(Math.sqrt(val)));
                        else display.setText("Invalid Input");
                    }
                }
            });
        }
    }

    private void calculateResult() {
        if (!Double.isNaN(firstValue) && !display.getText().toString().isEmpty()) {
            try {
                secondValue = Double.parseDouble(display.getText().toString());
            } catch (NumberFormatException e) {
                return;
            }

            switch (currentAction) {
                case ADDITION: firstValue = firstValue + secondValue; break;
                case SUBTRACTION: firstValue = firstValue - secondValue; break;
                case MULTIPLICATION: firstValue = firstValue * secondValue; break;
                case DIVISION:
                    if (secondValue != 0) firstValue = firstValue / secondValue;
                    else { display.setText("Error (Div by 0)"); return; }
                    break;
                case POWER: firstValue = Math.pow(firstValue, secondValue); break;
            }
            display.setText(String.valueOf(firstValue));
            firstValue = Double.NaN;
        }
    }
}

