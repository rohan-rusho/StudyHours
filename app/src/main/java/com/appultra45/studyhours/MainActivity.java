package com.appultra45.studyhours;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextTopics, editTextHours;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textStudyHoursResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextTopics = findViewById(R.id.editTextTopics);
        editTextHours = findViewById(R.id.editTextHours);
        btnCalculate = findViewById(R.id.btnCalculateStudyHours);
        btnCopy = findViewById(R.id.btnCopyStudyHours);
        btnShare = findViewById(R.id.btnShareStudyHours);
        btnReset = findViewById(R.id.btnResetStudyHours);
        resultCard = findViewById(R.id.resultCardStudyHours);
        textStudyHoursResult = findViewById(R.id.textStudyHoursResult);

        resultCard.setVisibility(View.VISIBLE);
        textStudyHoursResult.setText("Hours per topic will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateStudyHours();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateStudyHours() {
        String topicsStr = editTextTopics.getText().toString().trim();
        String hoursStr = editTextHours.getText().toString().trim();

        if (topicsStr.isEmpty() || hoursStr.isEmpty()) {
            Toast.makeText(this, "Enter topics and hours.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int topics = Integer.parseInt(topicsStr);
            double hours = Double.parseDouble(hoursStr);

            if (topics <= 0 || hours <= 0) {
                resultText = "Topics and hours must be positive.";
            } else {
                double perTopic = hours / topics;
                resultText = "Hours per Topic: " + String.format("%.2f", perTopic);
            }
            textStudyHoursResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textStudyHoursResult.setText("Hours per topic will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("StudyHours Result", resultText);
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
        editTextTopics.setText("");
        editTextHours.setText("");
        resultText = "";
        textStudyHoursResult.setText("Hours per topic will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}