package com.example.stockscout;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;

import com.example.stockscout.db.AppDatabase;
import com.example.stockscout.model.Item;
import com.example.stockscout.network.RetrofitClient;
import com.example.stockscout.util.AliasResolver;
import com.example.stockscout.worker.SyncWorker;

import java.util.Arrays;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    EditText search;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        search = findViewById(R.id.searchInput);
        Button searchBtn = findViewById(R.id.searchBtn);

        fetchItems();

        searchBtn.setOnClickListener(v -> {

            List<Item> items =
                    AppDatabase.get(this).itemDao().getAll();

            Log.d("DB", "Items count: " + items.size());

            Item item = AliasResolver.resolve(
                    search.getText().toString().trim(),
                    items
            );

            if (item != null) {

                Intent intent =
                        new Intent(this, ItemDetailActivity.class);

                intent.putExtra("code", item.itemCode);

                startActivity(intent);

            } else {

                Toast.makeText(
                        this,
                        "Item not found",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        WorkManager.getInstance(this)
                .enqueue(
                        new OneTimeWorkRequest.Builder(
                                SyncWorker.class
                        ).build()
                );
    }

    // right now i add in database but we can do that with json as well
    private void fetchItems() {

        AppDatabase db = AppDatabase.get(this);

        db.itemDao().clear();

        List<Item> sampleItems = Arrays.asList(

                new Item(
                        "WGT-A",
                        "Widget A",
                        "EA",
                        10,
                        "123456789012,1234567890123,01234567890128,SUP-A"
                ),

                new Item(
                        "WGT-B",
                        "Widget B",
                        "BOX",
                        5,
                        "987654321098,9876543210987,SUP-B"
                ),

                new Item(
                        "WGT-C",
                        "Widget C",
                        "PCS",
                        20,
                        "111111111111,1111111111111,SUP-C"
                ),

                new Item(
                        "WGT-D",
                        "Widget D",
                        "EA",
                        15,
                        "222222222222,2222222222222,SUP-D"
                ),

                new Item(
                        "WGT-E",
                        "Widget E",
                        "BOX",
                        8,
                        "333333333333,3333333333333,SUP-E"
                ),

                new Item(
                        "WGT-F",
                        "Widget F",
                        "PCS",
                        12,
                        "444444444444,4444444444444,SUP-F"
                ),

                new Item(
                        "WGT-G",
                        "Widget G",
                        "EA",
                        7,
                        "555555555555,5555555555555,SUP-G"
                )
        );

        db.itemDao().insertAll(sampleItems);

        Log.d("DB", "Dummy items inserted");
    }
}