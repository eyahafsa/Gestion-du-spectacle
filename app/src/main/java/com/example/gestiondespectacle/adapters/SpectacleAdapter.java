package com.example.gestiondespectacle.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gestiondespectacle.R;
import com.example.gestiondespectacle.models.Spectacle;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class SpectacleAdapter extends RecyclerView.Adapter<SpectacleAdapter.ViewHolder> {
    private List<Spectacle> data;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Spectacle spectacle);
    }

    public SpectacleAdapter(List<Spectacle> data, OnItemClickListener listener) {
        this.data = data;
        this.listener = listener;
    }

    public void updateData(List<Spectacle> newData) {
        this.data = newData;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_spectacle, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Spectacle s = data.get(position);
        holder.title.setText(s.getTitre());

        // Formater la date correctement
        try {
            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault());
            SimpleDateFormat outputFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
            Date date = inputFormat.parse(s.getDateS());
            holder.date.setText(outputFormat.format(date));
        } catch (Exception e) {
            holder.date.setText(s.getDateS()); // Fallback si le parsing échoue
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(s);
            }
        });
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView title, date;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.spectacle_title);
            date = itemView.findViewById(R.id.spectacle_date);
        }
    }
}