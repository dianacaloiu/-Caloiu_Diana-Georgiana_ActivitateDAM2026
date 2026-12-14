package com.example.pregatiretest3;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface SarcinaDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<Sarcina>sarcini);

    @Query("SELECT * FROM Sarcina")List<Sarcina> getAll();

    @Query("SELECT COUNT(*) FROM Sarcina WHERE completed=0") int nrNefinalizate();

    @Query("SELECT * FROM Sarcina WHERE id=:id") Sarcina getById(int id);

    @Update
    void update(Sarcina sarcina);

    @Delete
    void delete(Sarcina sarcina);


}
