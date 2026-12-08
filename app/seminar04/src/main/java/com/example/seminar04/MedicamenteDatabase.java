package com.example.seminar04;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Medicament.class}, version = 1, exportSchema = false)
public abstract class MedicamenteDatabase extends RoomDatabase {
    public abstract MedicamentDao medicamentDao();
    private static MedicamenteDatabase instance;
    public static synchronized MedicamenteDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                    context.getApplicationContext(),
                    MedicamenteDatabase.class,
                    "medicamente_db").build();
        }
        return instance;
    }
}