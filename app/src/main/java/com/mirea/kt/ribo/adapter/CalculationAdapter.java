package com.mirea.kt.ribo.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.mirea.kt.ribo.R;
import com.mirea.kt.ribo.model.Calculation;

import java.util.ArrayList;

public class CalculationAdapter extends RecyclerView.Adapter<CalculationAdapter.ViewHolder> {

    private Context context;
    private ArrayList<Calculation> calculations;

    public CalculationAdapter(Context context, ArrayList<Calculation> calculations) {
        this.context = context;
        this.calculations = calculations;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_calculation, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Calculation calculation = calculations.get(position);
        holder.calculationName.setText(calculation.getName());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, calculation.getActivityClass());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return calculations.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView calculationName;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            calculationName = itemView.findViewById(R.id.calculation_name);
        }
    }
}