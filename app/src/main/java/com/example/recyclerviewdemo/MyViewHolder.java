package com.example.recyclerviewdemo;

import android.widget.ImageView;
import android.widget.TextView;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

public class MyViewHolder extends RecyclerView.ViewHolder {
    ImageView icon;
    TextView text;

    public MyViewHolder(View itemView) {
        super(itemView);
        icon = itemView.findViewById(R.id.item_icon);
        text = itemView.findViewById(R.id.item_text);
    }
}