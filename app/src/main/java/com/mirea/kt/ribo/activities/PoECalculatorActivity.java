package com.mirea.kt.ribo.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.mirea.kt.ribo.R;
import com.mirea.kt.ribo.utils.PoEUtils;

import java.util.Arrays;
import java.util.List;


public class PoECalculatorActivity extends AppCompatActivity {
    private EditText voltageInput, lengthInput, deviceCountInput;
    private Spinner cableTypeSpinner;
    private TextView resultOutput;
    private Button calculateButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_poe_calculator);

        voltageInput = findViewById(R.id.voltage_input);
        lengthInput = findViewById(R.id.length_input);
        deviceCountInput = findViewById(R.id.device_count_input);
        cableTypeSpinner = findViewById(R.id.cable_type_spinner);
        resultOutput = findViewById(R.id.result_output);
        calculateButton = findViewById(R.id.calculate_button);

        List<String> cableTypes = Arrays.asList("Cat5e", "Cat6", "Cat6a");
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                cableTypes
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        cableTypeSpinner.setAdapter(adapter);

        calculateButton.setOnClickListener(view -> calculate());
    }

    private void calculate() {
        try {
            double voltage = Double.parseDouble(voltageInput.getText().toString());
            double length = Double.parseDouble(lengthInput.getText().toString());
            int devices = Integer.parseInt(deviceCountInput.getText().toString());
            String cableType = cableTypeSpinner.getSelectedItem().toString();

            String result = PoEUtils.calculatePoe(voltage, length, devices, cableType);
            resultOutput.setText(result);

        } catch (Exception e) {
            resultOutput.setText("Ошибка ввода. Проверьте значения.");
        }
    }
}