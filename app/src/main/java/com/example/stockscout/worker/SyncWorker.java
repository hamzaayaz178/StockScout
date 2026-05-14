package com.example.stockscout.worker;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import com.example.stockscout.db.AppDatabase;
import com.example.stockscout.model.PickQueue;
import com.example.stockscout.network.RetrofitClient;

import java.io.IOException;
import java.util.List;

import retrofit2.Response;

public class SyncWorker extends Worker {

    public SyncWorker(@NonNull Context context, @NonNull WorkerParameters params) {
        super(context, params);
    }

    @NonNull
    @Override
    public Result doWork() {
        AppDatabase db = AppDatabase.get(getApplicationContext());

        List<PickQueue> pending = db.pickDao().pending();

        for (PickQueue pick : pending) {
            try {
                Response<Void> response = RetrofitClient.get().pushPick(pick).execute();

                if (response.isSuccessful()) {
                    pick.synced = true;
                    db.pickDao().update(pick);
                } else {
                    return Result.retry();
                }
            } catch (IOException e) {
                return Result.retry();
            }
        }
        return Result.success();
    }
}