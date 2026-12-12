package com.example.pregatiretest;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface ClientDAO {
    @Insert
    void insertAll(List<Client> clienti);

    @Query("SELECT * FROM Client ORDER BY nume")
    List<Client> getOrdonat();

    @Query("SELECT COUNT(*) FROM Client WHERE extraoptiuni=:valoare")
    int numaraCuExtraoptiuni(String valoare);

    @Query("DELETE FROM Client")
    void deleteAll();
}
