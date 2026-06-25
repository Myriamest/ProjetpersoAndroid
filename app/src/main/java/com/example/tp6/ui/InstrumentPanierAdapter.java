package com.example.tp6.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.tp6.R;
import com.example.tp6.model.Instrument;

import java.util.ArrayList;
import java.util.List;

public class InstrumentPanierAdapter extends RecyclerView.Adapter<InstrumentPanierAdapter.VH> {

    private List<Instrument> items = new ArrayList<>();

    public void setItems(List<Instrument> list) {
        this.items = list;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_panier, parent, false);

        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {

        Instrument i = items.get(position);

        h.tvName.setText(i.getName());
        h.tvDescription.setText(i.getDescription());

        String url = i.getImage();
        if (url != null && !url.startsWith("http")) {
            url = "http://10.0.2.2:8000/images/" + url;
        }

        Glide.with(h.itemView.getContext())
                .load(url)
                .into(h.img);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class VH extends RecyclerView.ViewHolder {

        ImageView img;
        TextView tvName, tvDescription;

        VH(View v) {
            super(v);
            img = v.findViewById(R.id.imgInstrument);
            tvName = v.findViewById(R.id.tvName);
            tvDescription = v.findViewById(R.id.tvDescription);
        }
    }
}