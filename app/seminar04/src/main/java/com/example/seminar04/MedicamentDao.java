package com.example.seminar04;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface MedicamentDao {
    @Insert
    long insert(Medicament medicament);
    @Query("SELECT * FROM medicamente")
    List<Medicament> getAll();

    @Query("SELECT * FROM medicamente WHERE denumire LIKE '%' || :text || '%'")
    List<Medicament> cautaDupaDenumire(String text);

    @Update
    int update(Medicament medicament);

    @Delete
    int delete(Medicament medicament);
}