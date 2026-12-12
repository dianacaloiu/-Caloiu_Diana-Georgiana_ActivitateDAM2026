package com.example.pregatiretest;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Client.class}, version=1)
public abstract class ClientDatabase extends RoomDatabase {
    private static ClientDatabase instance;
    public abstract ClientDAO clientDAO();

    public static ClientDatabase getInstance(Context context){
        if(instance==null){
            instance= Room.databaseBuilder(context.getApplicationContext(), ClientDatabase.class, "clienti.db").allowMainThreadQueries().build();
        }
        return instance;
    }


}
