package com.loremod.alphabetskinmcpemo;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText editTextPrincipal, editTextRate;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textInterestPerMResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextPrincipal = findViewById(R.id.editTextPrincipal);
        editTextRate = findViewById(R.id.editTextRate);
        btnCalculate = findViewById(R.id.btnCalculateInterestPerM);
        btnCopy = findViewById(R.id.btnCopyInterestPerM);
        btnShare = findViewById(R.id.btnShareInterestPerM);
        btnReset = findViewById(R.id.btnResetInterestPerM);
        resultCard = findViewById(R.id.resultCardInterestPerM);
        textInterestPerMResult = findViewById(R.id.textInterestPerMResult);

        resultCard.setVisibility(View.VISIBLE);
        textInterestPerMResult.setText("Monthly interest will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateInterestPerM();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateInterestPerM() {
        String principalStr = editTextPrincipal.getText().toString().trim();
        String rateStr = editTextRate.getText().toString().trim();

        if (principalStr.isEmpty() || rateStr.isEmpty()) {
            Toast.makeText(this, "Enter principal and rate.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double principal = Double.parseDouble(principalStr);
            double annualRate = Double.parseDouble(rateStr);

            if (principal < 0 || annualRate < 0) {
                resultText = "Principal and rate must be positive.";
                btnCopy.setVisibility(View.GONE);
                btnShare.setVisibility(View.GONE);
            } else {
                double monthlyInterest = principal * (annualRate / 100.0) / 12.0;
                resultText = "Monthly Interest: " + String.format("%.2f", monthlyInterest);
                btnCopy.setVisibility(View.VISIBLE);
                btnShare.setVisibility(View.VISIBLE);
            }

            textInterestPerMResult.setText(resultText);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textInterestPerMResult.setText("Monthly interest will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("InterestPerM Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextPrincipal.setText("");
        editTextRate.setText("");
        resultText = "";
        textInterestPerMResult.setText("Monthly interest will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}