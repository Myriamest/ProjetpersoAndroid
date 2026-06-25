package com.example.tp6.ui;

import android.graphics.Color;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.tp6.R;
import com.example.tp6.cart.PanierManager;
import com.example.tp6.model.Instrument;

import java.util.ArrayList;
import java.util.List;

public class InstrumentAdapter extends RecyclerView.Adapter<InstrumentAdapter.VH> {

    private List<Instrument> items = new ArrayList<>();

    public void setItems(List<Instrument> list) {
        this.items = list;
        Log.d("ADAPTER", "Instruments chargés = " + list.size());
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_instrument, parent, false);

        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {

        Instrument i = items.get(position);

        h.tvName.setText(i.getName());
        h.tvDescription.setText(i.getDescription());

        // IMAGE
        String url = i.getImage();
        if (url != null && !url.startsWith("http")) {
            url = "http://10.0.2.2:8000/images/" + url;
        }

        Glide.with(h.itemView.getContext())
                .load(url)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_delete)
                .into(h.imgInstrument);

        // =========================
        // DISPONIBILITÉ (VIGNETTE)
        // =========================
        if (i.isDisponible()) {

            h.tvStatus.setText("DISPONIBLE");
            h.tvStatus.setBackgroundColor(Color.parseColor("#4CAF50"));

            h.btnAjouterPanier.setEnabled(true);
            h.btnAjouterPanier.setAlpha(1f);

        } else {

            h.tvStatus.setText("INDISPONIBLE");
            h.tvStatus.setBackgroundColor(Color.parseColor("#F44336"));

            h.btnAjouterPanier.setEnabled(false);
            h.btnAjouterPanier.setAlpha(0.4f);
        }

        // =========================
        // AJOUT PANIER
        // =========================
        h.btnAjouterPanier.setOnClickListener(v -> {

            if (!i.isDisponible()) {
                Toast.makeText(v.getContext(),
                        "Instrument indisponible",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            PanierManager.add(v.getContext(), i.getId());

            Log.d("PANIER", "Ajout id=" + i.getId());

            Toast.makeText(
                    v.getContext(),
                    i.getName() + " ajouté au panier",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class VH extends RecyclerView.ViewHolder {

        ImageView imgInstrument;
        TextView tvName, tvDescription, tvStatus;
        Button btnAjouterPanier;

        VH(@NonNull View v) {
            super(v);

            imgInstrument = v.findViewById(R.id.imgInstrument);
            tvName = v.findViewById(R.id.tvName);
            tvDescription = v.findViewById(R.id.tvDescription);
            tvStatus = v.findViewById(R.id.tvStatus);
            btnAjouterPanier = v.findViewById(R.id.btnAjouterPanier);
        }
    }
}