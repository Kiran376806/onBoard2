package com.example.meditrack.medicines;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.meditrack.R;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import android.graphics.Color;


public class MedicineAdapter extends RecyclerView.Adapter<MedicineAdapter.ViewHolder> {

        Context context;
        List<MedicineModel> list;
        List<MedicineModel> fullList;

        public MedicineAdapter(Context context, List<MedicineModel> list) {
            this.context = context;
            this.list = list;
            this.fullList = new ArrayList<>(list);
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView tvName, tvBatch, tvExpiry, tvQty;
            ImageView btnEdit, btnDelete;

            ViewHolder(View v) {
                super(v);
                tvName = v.findViewById(R.id.tvName);
                tvBatch = v.findViewById(R.id.tvBatch);
                tvExpiry = v.findViewById(R.id.tvExpiry);
                tvQty = v.findViewById(R.id.tvQty);
                btnEdit = v.findViewById(R.id.btnEdit);
                btnDelete = v.findViewById(R.id.btnDelete);
            }
        }

        @Override
        public ViewHolder onCreateViewHolder(ViewGroup p, int v) {
            return new ViewHolder(LayoutInflater.from(context)
                    .inflate(R.layout.item_medicine, p, false));
        }

        @Override
        public void onBindViewHolder(ViewHolder h, int pos) {
            MedicineModel m = list.get(pos);

            h.tvName.setText(m.name);
            h.tvBatch.setText("Batch: " + m.batch);
            h.tvExpiry.setText("Exp: " + m.expiry);
            h.tvQty.setText("Stock: " + m.quantity + " units");

            // 🔴 Expiry warning
            if (isExpiringSoon(m.expiry)) {
                h.tvExpiry.setTextColor(Color.RED);
            } else {
                h.tvExpiry.setTextColor(Color.BLACK);
            }

            h.btnDelete.setOnClickListener(v -> {
                new MedicineDbHelper(context).deleteMedicine(m.id);
                list.remove(pos);
                notifyItemRemoved(pos);
            });

            h.btnEdit.setOnClickListener(v ->
                    new EditMedicineDialog(context, m, this::refresh).show()
            );
        }

        boolean isExpiringSoon(String date) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                Date exp = sdf.parse(date);
                long diff = exp.getTime() - System.currentTimeMillis();
                return diff <= (30L * 24 * 60 * 60 * 1000); // 30 days
            } catch (Exception e) {
                return false;
            }
        }

    public void updateList(List<MedicineModel> newList) {
        this.list = new ArrayList<>(newList);     // current displayed list
        this.fullList = new ArrayList<>(newList); // full list for search
        notifyDataSetChanged();                   // refresh RecyclerView
    }


    public void filter(String text) {
            list.clear();
            for (MedicineModel m : fullList) {
                if (m.name.toLowerCase().contains(text.toLowerCase()) ||
                        m.batch.toLowerCase().contains(text.toLowerCase())) {
                    list.add(m);
                }
            }
            notifyDataSetChanged();
        }

        public void refresh() {
            notifyDataSetChanged();
        }

        @Override
        public int getItemCount() {
            return list.size();
        }


}


