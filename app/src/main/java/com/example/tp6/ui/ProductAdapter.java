package com.example.tp6.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tp6.R;
import com.example.tp6.model.Categorie;

import java.util.ArrayList;
import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.VH> {

    public interface OnClick {
        void onCategorieClick(Categorie categorie);
    }

    private List<Categorie> items = new ArrayList<>();
    private OnClick listener;

    public void setItems(List<Categorie> list) {
        items = list;
        notifyDataSetChanged();
    }

    public void setListener(OnClick l) {
        listener = l;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_categories, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Categorie c = items.get(position);

        h.tvName.setText(c.getName());

        h.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCategorieClick(c);
            }
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class VH extends RecyclerView.ViewHolder {

        TextView tvName;

        VH(@NonNull View v) {
            super(v);
            tvName = v.findViewById(R.id.tvName);
        }
    }
}