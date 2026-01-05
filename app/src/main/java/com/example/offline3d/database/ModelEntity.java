package com.example.offline3d.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "models")
public class ModelEntity {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String modelName;
    public String modelPath;

    public ModelEntity(String modelName, String modelPath) {
        this.modelName = modelName;
        this.modelPath = modelPath;
    }
}
