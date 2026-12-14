package com.example.pregatiretest3;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Sarcina.class}, version = 1, exportSchema = false)
public abstract class SarcinaDatabase extends RoomDatabase {
    private static SarcinaDatabase instance;
    public abstract SarcinaDAO sarcinaDAO();

    public static SarcinaDatabase getInstance(Context context){
        if(instance==null){
            instance= Room.databaseBuilder(context.getApplicationContext(), SarcinaDatabase.class, "sarcina.db").allowMainThreadQueries().build();
        }
        return instance;
    }
}
