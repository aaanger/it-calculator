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
import com.mirea.kt.ribo.utils.SubnetUtils;

public class SubnetCalculatorActivity extends AppCompatActivity {

    private EditText ipInput, maskInput;
    private TextView resultOutput;
    private Button calculateButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_subnet_calculator);

        ipInput = findViewById(R.id.ipInput);
        maskInput = findViewById(R.id.maskInput);
        resultOutput = findViewById(R.id.resultOutput);
        calculateButton = findViewById(R.id.calculateButton);

        calculateButton.setOnClickListener(v -> {
            String ip = ipInput.getText().toString();
            String mask = maskInput.getText().toString();
            String result = SubnetUtils.calculateSubnet(ip, mask);
            resultOutput.setText(result);
        });
    }
}