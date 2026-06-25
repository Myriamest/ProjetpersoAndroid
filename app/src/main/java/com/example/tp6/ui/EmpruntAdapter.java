package com.example.tp6.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tp6.R;
import com.example.tp6.model.Emprunt;
import com.example.tp6.model.InstrumentMini;

import java.util.ArrayList;
import java.util.List;

public class EmpruntAdapter extends RecyclerView.Adapter<EmpruntAdapter.VH> {

    private List<Emprunt> items = new ArrayList<>();

    public void setItems(List<Emprunt> list) {
        if (list == null) {
            this.items = new ArrayList<>();
        } else {
            this.items = list;
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_emprunt, parent, false);

        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {

        Emprunt e = items.get(position);

        if (e == null) return;

        // ID
        h.tvId.setText("Emprunt #" + safe(e.getId()));

        // STATUS
        h.tvStatus.setText("Statut : " + safe(e.getStatus()));

        // DATES
        h.tvDate.setText("Début : " + safe(e.getDateEmprunt()));
        h.tvRetour.setText("Retour prévu : " + safe(e.getDateRetourPrevue()));

        // INSTRUMENTS
        StringBuilder sb = new StringBuilder();

        List<InstrumentMini> instruments = e.getInstruments();

        if (instruments != null && !instruments.isEmpty()) {

            for (InstrumentMini i : instruments) {

                if (i != null && i.getName() != null) {
                    sb.append("• ")
                            .append(i.getName())
                            .append("\n");
                }
            }

        } else {
            sb.append("Aucun instrument");
        }

        h.tvInstruments.setText(sb.toString().trim());
    }

    @Override
    public int getItemCount() {
        return items != null ? items.size() : 0;
    }

    // SAFE helper
    private String safe(String value) {
        return value != null ? value : "-";
    }

    private String safe(int value) {
        return String.valueOf(value);
    }

    static class VH extends RecyclerView.ViewHolder {

        TextView tvId;
        TextView tvStatus;
        TextView tvDate;
        TextView tvRetour;
        TextView tvInstruments;

        VH(View v) {
            super(v);

            tvId = v.findViewById(R.id.tvId);
            tvStatus = v.findViewById(R.id.tvStatus);
            tvDate = v.findViewById(R.id.tvDate);
            tvRetour = v.findViewById(R.id.tvRetour);
            tvInstruments = v.findViewById(R.id.tvInstruments);
        }
    }
}