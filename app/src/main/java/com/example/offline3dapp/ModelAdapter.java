package com.example.offline3dapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.offline3d.database.ModelEntity;

import java.util.List;

public class ModelAdapter extends RecyclerView.Adapter<ModelAdapter.ViewHolder> {

    List<ModelEntity> modelList;
    Context context;

    public ModelAdapter(Context context, List<ModelEntity> modelList) {
        this.context = context;
        this.modelList = modelList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_model, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        ModelEntity model = modelList.get(position);

        holder.tvName.setText(model.modelName);

        holder.itemView.setOnClickListener(v -> {

            Toast.makeText(context,
                    "Clicked: " + model.modelName,
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(context, ModelViewerActivity.class);
            intent.putExtra("model_path", model.modelPath);
            context.startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return modelList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvName;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvModelName);
        }
    }
}
