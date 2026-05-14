package com.example.stockscout.db;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.stockscout.model.Item;
import com.example.stockscout.model.PickQueue;

@Database(entities = {Item.class, PickQueue.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase INSTANCE;

    public abstract ItemDao itemDao();
    public abstract PickDao pickDao();

    public static synchronized AppDatabase get(Context context) {
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(
                    context,
                    AppDatabase.class,
                    "stockscout.db"
            ).allowMainThreadQueries().build();
        }
        return INSTANCE;
    }
}