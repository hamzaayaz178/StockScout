package com.example.stockscout.db;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.stockscout.model.Item;

import java.util.List;

@Dao
public interface ItemDao {
    @Insert
    void insertAll(List<Item> items);

    @Query("SELECT * FROM Item")
    List<Item> getAll();

    @Update
    void update(Item item);

    @Query("DELETE FROM Item")
    void clear();
}