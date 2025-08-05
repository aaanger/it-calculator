package com.mirea.kt.ribo.activities;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.mirea.kt.ribo.R;
import com.mirea.kt.ribo.adapter.CalculationAdapter;
import com.mirea.kt.ribo.model.Calculation;

import java.util.ArrayList;

public class MainPageActivity extends AppCompatActivity {
    private ArrayList<Calculation> calculations;
    private CalculationAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_page);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        calculations = new ArrayList<>();
        calculations.add(new Calculation("IP-Подсеть", SubnetCalculatorActivity.class));
        calculations.add(new Calculation("Время передачи данных", DataTransferActivity.class));
        calculations.add(new Calculation("Генерация пароля", PasswordGeneratorActivity.class));
        calculations.add(new Calculation("PoE расчет", PoECalculatorActivity.class));

        adapter = new CalculationAdapter(this, calculations);
        recyclerView.setAdapter(adapter);
    }
}