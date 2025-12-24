package com.example.calculator;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private TextView textView;
    private double firstValue = 0;
    private String operator = "";
    private boolean isNewOp = true;

    @SuppressLint({"MissingInflatedId", "CutPasteId"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        textView = findViewById(R.id.textView);
        int[] numberIds = {
                R.id.button1, R.id.button2, R.id.button3,
                R.id.button16, R.id.button24, R.id.button23,
                R.id.button22, R.id.button21, R.id.button20,
                R.id.button25
        };
        View.OnClickListener numberListener = v -> {
            Button b = (Button) v;
            if (isNewOp) {
                textView.setText("");
                isNewOp = false;
            }
            textView.append(b.getText().toString());
        };
        for (int id : numberIds) {
            findViewById(id).setOnClickListener(numberListener);
        }
        findViewById(R.id.button19).setOnClickListener(v -> prepareOp("+"));
        findViewById(R.id.button18).setOnClickListener(v -> prepareOp("-"));
        findViewById(R.id.button30).setOnClickListener(v -> prepareOp("*"));
        findViewById(R.id.button28).setOnClickListener(v -> prepareOp("/"));

        findViewById(R.id.button27).setOnClickListener(v -> {
            textView.setText("0");
            firstValue = 0;
            isNewOp = true;
        });



        findViewById(R.id.button40).setOnClickListener(v -> {
            if(operator.isEmpty()) return;
            double secondValue = Double.parseDouble(textView.getText().toString());
            double result = 0;
            switch (operator) {
                case "+": result = firstValue + secondValue; break;
                case "-": result = firstValue - secondValue; break;
                case "*": result = firstValue * secondValue; break;
                case "/": if (secondValue != 0) result = firstValue / secondValue; break;
            }
            textView.setText(String.valueOf(result));
            isNewOp = true;
            operator="";

        });
        TextView txtResult = findViewById(R.id.textView);
        Button btnDot = findViewById(R.id.button26);

        btnDot.setOnClickListener(v -> {
            String text = txtResult.getText().toString();

            if (text.isEmpty()) {
                txtResult.setText("0.");
            } else if (!text.contains(".")) {
                txtResult.append(".");
            }
        });



    }
    private void prepareOp(String op) {
        firstValue = Double.parseDouble(textView.getText().toString());
        operator = op;
        isNewOp = true;
    }
}