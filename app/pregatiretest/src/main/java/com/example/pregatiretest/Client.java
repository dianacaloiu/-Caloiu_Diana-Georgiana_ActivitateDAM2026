package com.example.pregatiretest;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity
public class Client {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String nume;
    private String dataContract;
    private String tipAbonament;
    private double pret;
    private String extraoptiuni;

    public Client(){};

    @Ignore
    public  Client(String nume, String dataContract, String tipAbonament, double pret, String extraoptiuni){
        this.nume=nume;
        this.dataContract=dataContract;
        this.tipAbonament=tipAbonament;
        this.pret=pret;
        this.extraoptiuni=extraoptiuni;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getDataContract() {
        return dataContract;
    }

    public void setDataContract(String dataContract) {
        this.dataContract = dataContract;
    }

    public String getTipAbonament() {
        return tipAbonament;
    }

    public void setTipAbonament(String tipAbonament) {
        this.tipAbonament = tipAbonament;
    }

    public double getPret() {
        return pret;
    }

    public void setPret(double pret) {
        this.pret = pret;
    }

    public String getExtraoptiuni() {
        return extraoptiuni;
    }

    public void setExtraoptiuni(String extraoptiuni) {
        this.extraoptiuni = extraoptiuni;
    }

    @Override
    public String toString(){
        return nume + ", "+ dataContract+", "+tipAbonament+", "+pret+" lei "+extraoptiuni;
    }
}
