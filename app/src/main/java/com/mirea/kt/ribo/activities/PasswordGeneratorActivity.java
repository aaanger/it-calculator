package com.mirea.kt.ribo.activities;

import static com.mirea.kt.ribo.utils.PasswordUtils.copyToClipboard;

import android.content.ClipData;
import android.content.ClipboardManager;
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
import com.mirea.kt.ribo.utils.PasswordUtils;

public class PasswordGeneratorActivity extends AppCompatActivity {

    private TextView passwordOutput;
    private EditText passwordLengthInput;
    private Button generateButton, copyButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_password_generator);

        passwordOutput = findViewById(R.id.passwordOutput);
        passwordLengthInput = findViewById(R.id.passwordLengthInput);

        generateButton = findViewById(R.id.generateButton);
        copyButton = findViewById(R.id.copyButton);

        generateButton.setOnClickListener(v -> {
            String passwordLengthText = passwordLengthInput.getText().toString();

            if (!passwordLengthText.isEmpty()) {
                int passwordLength = Integer.parseInt(passwordLengthText);
                passwordOutput.setText(PasswordUtils.generatePassword(passwordLength));
            }
            else {
                passwordOutput.setText("Введите длину пароля!");
            }
        });

        copyButton.setOnClickListener(v -> copyToClipboard(this, passwordOutput.getText().toString()));
    }
}