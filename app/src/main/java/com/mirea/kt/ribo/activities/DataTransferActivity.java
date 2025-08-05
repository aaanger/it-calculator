package com.mirea.kt.ribo.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.mirea.kt.ribo.R;
import com.mirea.kt.ribo.utils.DataTransferUtils;

public class DataTransferActivity extends AppCompatActivity {

    private EditText dataSizeInput, speedInput;
    private TextView resultOutput;
    private Button calculateButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_data_transfer);

        dataSizeInput = findViewById(R.id.dataSizeInput);
        speedInput = findViewById(R.id.speedInput);
        resultOutput = findViewById(R.id.resultOutput);
        calculateButton = findViewById(R.id.calculateButton);

        calculateButton.setOnClickListener(v -> {
            String dataSize = dataSizeInput.getText().toString();
            String speed = speedInput.getText().toString();
            String result = DataTransferUtils.calculateTransferTime(dataSize, speed);
            resultOutput.setText(result);
        });
    }
}