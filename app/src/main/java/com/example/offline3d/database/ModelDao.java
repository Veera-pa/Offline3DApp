package com.example.offline3d.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface ModelDao {

    @Insert
    void insertModel(ModelEntity model);

    @Query("SELECT * FROM models")
    List<ModelEntity> getAllModels();

    @Delete
    void deleteModel(ModelEntity model);
}
