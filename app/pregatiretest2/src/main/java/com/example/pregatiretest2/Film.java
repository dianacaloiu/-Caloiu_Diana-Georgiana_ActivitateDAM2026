package com.example.pregatiretest2;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "Film")
public class Film {
    @PrimaryKey(autoGenerate = false)
    private  int id;
    private String titlu;
    private String regizor;
    private int an;
    private String gen;
    private boolean vazut ;

    public Film (){}

    @Ignore
    public Film(int id, String titlu, String regizor, int an, String gen, boolean vazut){
        this.id=id;
        this.titlu=titlu;
        this.regizor=regizor;
        this.an=an;
        this.gen=gen;
        this.vazut=vazut;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitlu() {
        return titlu;
    }

    public void setTitlu(String titlu) {
        this.titlu = titlu;
    }

    public String getRegizor() {
        return regizor;
    }

    public void setRegizor(String regizor) {
        this.regizor = regizor;
    }

    public int getAn() {
        return an;
    }

    public void setAn(int an) {
        this.an = an;
    }

    public String getGen() {
        return gen;
    }

    public void setGen(String gen) {
        this.gen = gen;
    }

    public boolean isVazut() {
        return vazut;
    }

    public void setVazut(boolean vazut) {
        this.vazut = vazut;
    }

    @Override
    public String toString(){
        return id + " | " + titlu + " | " + regizor + " | " + an + " | " + gen + " | văzut: " + vazut;
    }
}
