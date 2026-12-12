package com.example.pregatiretest;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class StatisticaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_statistica);

        TextView tv= findViewById(R.id.caloiu_diana_tv_statistica);
        int nr=ClientDatabase.getInstance(this).clientDAO().numaraCuExtraoptiuni("DA");
        tv.setText(getString(R.string.text_statistica)+" "+nr);
    }
}