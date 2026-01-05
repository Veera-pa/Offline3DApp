package com.example.offline3dapp;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.offline3d.database.AppDatabase;
import com.example.offline3d.database.ModelEntity;

import java.util.List;

public class ModelListActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ModelAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_model_list);

        recyclerView = findViewById(R.id.recyclerModels);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<ModelEntity> modelList =
                AppDatabase.getInstance(this)
                        .modelDao()
                        .getAllModels();

        Toast.makeText(this,
                "Models count: " + modelList.size(),
                Toast.LENGTH_LONG).show();

        adapter = new ModelAdapter(this, modelList);
        recyclerView.setAdapter(adapter);
    }
}
