package com.example.meditrack.alert;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.meditrack.R;
import com.example.meditrack.medicines.MedicineModel;

import java.util.List;

public class AlertAdapter extends RecyclerView.Adapter<AlertAdapter.ViewHolder> {

    Context context;
    List<MedicineModel> list;

    public AlertAdapter(Context context, List<MedicineModel> list) {
        this.context = context;
        this.list = list;
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvBatch, tvExpiry, tvQty;
        ViewHolder(View v) {
            super(v);
            tvName = v.findViewById(R.id.tvName);
            tvBatch = v.findViewById(R.id.tvBatch);
            tvExpiry = v.findViewById(R.id.tvExpiry);
            tvQty = v.findViewById(R.id.tvQty);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(context)
                .inflate(R.layout.item_medicine_alert, parent, false));
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        MedicineModel m = list.get(position);
        holder.tvName.setText(m.name);
        holder.tvBatch.setText("Batch: " + m.batch);
        holder.tvExpiry.setText("Exp: " + m.expiry);
        holder.tvQty.setText("Stock: " + m.quantity + " units");
    }

    @Override
    public int getItemCount() { return list.size(); }

    public void updateList(List<MedicineModel> newList) {
        list.clear();
        list.addAll(newList);
        notifyDataSetChanged();
    }
}
