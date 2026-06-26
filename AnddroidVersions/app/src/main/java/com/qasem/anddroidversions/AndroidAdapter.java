package com.qasem.anddroidversions;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AndroidAdapter extends RecyclerView.Adapter<AndroidAdapter.MyViewHolder>  {
    ArrayList<AndroidVersion_item> versionList;
    Context context;

    public AndroidAdapter(Context context, ArrayList<AndroidVersion_item> versionList) {
        this.context = context;
        this.versionList = versionList;
    }

    class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener  {
        ImageView imgLogo;
        TextView txtCodeName, txtVersion;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            imgLogo = itemView.findViewById(R.id.imgLogo);
            txtCodeName = itemView.findViewById(R.id.txtCodeName);
            txtVersion = itemView.findViewById(R.id.txtVersion);

            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View view) {

            int position = getAdapterPosition();

            AndroidVersion_item current =
                    versionList.get(position);

            Toast.makeText(context,
                    current.codeName + " (" + current.version + ")",
                    Toast.LENGTH_SHORT).show();
        }
    }
    @NonNull
    @Override
    public AndroidAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.androidversion, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        AndroidVersion_item current = versionList.get(position);

        holder.imgLogo.setImageResource(current.imageResId);

        holder.txtCodeName.setText(current.codeName);

        holder.txtVersion.setText(current.version);
        if (position % 2 == 0) {
            holder.itemView.setBackgroundColor(Color.parseColor("#FDF7B7"));
        } else {
            holder.itemView.setBackgroundColor(Color.parseColor("#A4DAFF"));
        }

    }

    @Override
    public int getItemCount() {
        return versionList.size();
    }

}
