package com.example.stockscout.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Item {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String itemCode;
    public String name;
    public String uom;
    public int quantity;
    public String aliases;

    public Item(String itemCode, String name, String uom, int quantity, String aliases) {
        this.itemCode = itemCode;
        this.name = name;
        this.uom = uom;
        this.quantity = quantity;
        this.aliases = aliases;
    }
}