package com.example.stockscout.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class PickQueue {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String itemCode;
    public int quantity;
    public long timestamp;
    public boolean synced;

    public PickQueue(String itemCode, int quantity, long timestamp, boolean synced) {
        this.itemCode = itemCode;
        this.quantity = quantity;
        this.timestamp = timestamp;
        this.synced = synced;
    }
}