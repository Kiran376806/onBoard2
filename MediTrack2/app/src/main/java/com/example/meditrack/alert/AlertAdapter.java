package com.example.meditrack.alert;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.meditrack.R;
import com.example.meditrack.medicines.MedicineModel;

import java.util.ArrayList;
import java.util.List;

public class AlertAdapter extends RecyclerView.Adapter<AlertAdapter.ViewHolder> {

    private Context context;
    private List<MedicineModel> list = new ArrayList<>();

    public AlertAdapter(Context context, List<MedicineModel> list) {
        this.context = context;
        if (list != null) this.list = list;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvBatch, tvExpiry, tvQty;

        ViewHolder(View v) {
            super(v);
            tvName = v.findViewById(R.id.tvName);
            tvBatch = v.findViewById(R.id.tvBatch);
            tvExpiry = v.findViewById(R.id.tvExpiry);
            tvQty = v.findViewById(R.id.tvQty);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_medicine_alert, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        MedicineModel m = list.get(position);

        holder.tvName.setText(m.name);
        holder.tvBatch.setText("Batch: " + m.batch);
        holder.tvExpiry.setText("Expiry: " + m.expiry);
        holder.tvQty.setText("Stock: " + m.quantity + " units");

        // 🔹 Optional: visual priority
        if (m.quantity <= 10) {
            holder.tvQty.setTextColor(Color.parseColor("#DC2626")); // red
        } else {
            holder.tvQty.setTextColor(Color.parseColor("#16A34A")); // green
        }
    }

    @Override
    public int getItemCount() {
        return list == null ? 0 : list.size();
    }

    // 🔹 SAFER update method
    public void updateList(List<MedicineModel> newList) {
        this.list = newList != null ? newList : new ArrayList<>();
        notifyDataSetChanged();
    }
}
