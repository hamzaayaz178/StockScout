package com.example.stockscout;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;

import com.example.stockscout.db.AppDatabase;
import com.example.stockscout.model.Item;
import com.example.stockscout.model.PickQueue;
import com.example.stockscout.worker.SyncWorker;

public class ItemDetailActivity extends AppCompatActivity {

    Item item;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        String code = getIntent().getStringExtra("code");

        for (Item i : AppDatabase.get(this).itemDao().getAll()) {
            if (i.itemCode.equals(code)) {
                item = i;
                break;
            }
        }

        TextView title = findViewById(R.id.title);
        TextView qty = findViewById(R.id.qty);
        Button pick = findViewById(R.id.pickBtn);

        title.setText(item.name + " (" + item.itemCode + ")");
        qty.setText("On Hand: " + item.quantity);

        pick.setOnClickListener(v -> {
            item.quantity -= 1;
            AppDatabase.get(this).itemDao().update(item);

            PickQueue queue = new PickQueue(
                    item.itemCode,
                    item.quantity,
                    System.currentTimeMillis(),
                    false
            );

            AppDatabase.get(this).pickDao().insert(queue);

            WorkManager.getInstance(this)
                    .enqueue(new OneTimeWorkRequest.Builder(SyncWorker.class).build());

            qty.setText("On Hand: " + item.quantity);
        });
    }
}