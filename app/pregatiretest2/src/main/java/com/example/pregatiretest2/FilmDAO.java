package com.example.pregatiretest2;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface FilmDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<Film> filme);

    @Query("SELECT * FROM Film")
    List<Film> getAll();

    @Query("SELECT * FROM Film WHERE id = :id")
    Film getById(int id);

    @Query("SELECT COUNT(*) FROM Film WHERE an > :an")
    int numaraDupaAn(int an);

    @Update
    void update(Film f);

    @Delete
    void delete(Film f);
}