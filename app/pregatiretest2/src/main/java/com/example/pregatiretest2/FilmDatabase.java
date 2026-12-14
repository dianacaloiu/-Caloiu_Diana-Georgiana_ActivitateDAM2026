package com.example.pregatiretest2;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
@Database(entities = {Film.class}, version = 1, exportSchema = false)
public abstract class FilmDatabase extends RoomDatabase {
    private static FilmDatabase instance;
    public abstract FilmDAO filmDAO();

    public static FilmDatabase getInstance(Context context){
        if(instance==null){
            instance= Room.databaseBuilder(context.getApplicationContext(), FilmDatabase.class, "filme.db").allowMainThreadQueries().build();
        }
        return instance;
    }
}
