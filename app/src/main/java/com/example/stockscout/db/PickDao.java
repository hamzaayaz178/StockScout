package com.example.stockscout.db;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.stockscout.model.PickQueue;

import java.util.List;

@Dao
public interface PickDao {
    @Insert
    void insert(PickQueue pick);

    @Query("SELECT * FROM PickQueue WHERE synced = 0")
    List<PickQueue> pending();

    @Update
    void update(PickQueue pick);
}