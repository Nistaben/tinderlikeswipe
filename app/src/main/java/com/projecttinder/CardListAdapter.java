package com.projecttinder;

import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.List;

public class CardListAdapter extends RecyclerView.Adapter<CardListAdapter.CardHolder> {

    List<CardItem> items;

    public CardListAdapter(List<CardItem> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public CardHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_card_list, parent, false);
        return new CardHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull CardHolder holder, int position) {
        CardItem item = items.get(position);

        holder.tvName.setText(item.name);
        holder.tvDesc.setText(item.description);

        if (item.imageUri != null && !item.imageUri.isEmpty()) {
            holder.img.setVisibility(View.VISIBLE);
            holder.tvInitial.setVisibility(View.GONE);
            if (item.imageUri.startsWith("http")) {
                Glide.with(holder.itemView.getContext())
                        .load(item.imageUri).centerCrop().into(holder.img);
            } else {
                Glide.with(holder.itemView.getContext())
                        .load(Uri.parse(item.imageUri)).centerCrop().into(holder.img);
            }
        } else {
            holder.img.setVisibility(View.GONE);
            holder.tvInitial.setVisibility(View.VISIBLE);
            holder.tvInitial.setText(String.valueOf(item.name.charAt(0)).toUpperCase());
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class CardHolder extends RecyclerView.ViewHolder {
        ImageView img;
        TextView tvInitial;
        TextView tvName;
        TextView tvDesc;

        CardHolder(View v) {
            super(v);
            img       = v.findViewById(R.id.imgThumb);
            tvInitial = v.findViewById(R.id.tvInitial);
            tvName    = v.findViewById(R.id.tvName);
            tvDesc    = v.findViewById(R.id.tvDesc);
        }
    }
}
