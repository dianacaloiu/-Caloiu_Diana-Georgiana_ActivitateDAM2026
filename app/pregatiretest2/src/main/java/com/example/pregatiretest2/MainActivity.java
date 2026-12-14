package com.example.pregatiretest2;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private static final String TAG="CICLU_VIATA";
    private List<Film> lista=new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnIncarca=findViewById(R.id.caloiu_diana_btn_incarca);
        Button btnSalveaza=findViewById(R.id.caloiu_diana_btn_salveaza_date);
        Button btnLista=findViewById(R.id.caloiu_diana_btn_lista);
        Button btnStatistica=findViewById(R.id.caloiu_diana_btn_statistica);

        btnIncarca.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                incarcaFisier();
            }
        });

        btnSalveaza.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                salveazaDate();
            }
        });

        btnLista.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, ListaActivity.class));
            }
        });

        btnStatistica.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               int nr=FilmDatabase.getInstance(MainActivity.this).filmDAO().numaraDupaAn(2000);
               Toast.makeText(MainActivity.this, getString(R.string.toast_statistica)+" "+nr, Toast.LENGTH_SHORT).show();
            }
        });

    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop");
    }


    private void incarcaFisier(){
        try{
            String json=citesteDinRaw();
            JSONObject radacina=new JSONObject(json);
            JSONArray vector=radacina.getJSONArray("filme");
            lista.clear();

            for(int i=0; i<vector.length();i++){
                JSONObject obj=vector.getJSONObject(i);
                Film f=new Film(
                        obj.getInt("id"),
                        obj.getString("titlu"),
                        obj.getString("regizor"),
                        obj.getInt("an"),
                        obj.getString("gen"), false);
                lista.add(f);
            }
            Toast.makeText(this, getString(R.string.toast_incarcate)+" "+lista.size(), Toast.LENGTH_SHORT).show();
        }catch (Exception e){
        Toast.makeText(this, "Eroare: "+ e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void salveazaDate(){
        if(lista.isEmpty()){
            Toast.makeText(this, R.string.toast_lista_goala, Toast.LENGTH_SHORT).show();
            return;
        }
        FilmDatabase.getInstance(this).filmDAO().insertAll(lista);
        Toast.makeText(this, getString(R.string.toast_salvate)+" "+lista.size(), Toast.LENGTH_SHORT).show();
    }

    private String citesteDinRaw()throws IOException{
        InputStream is=getResources().openRawResource(R.raw.filme);
        BufferedReader reader=new BufferedReader(new InputStreamReader(is));
        StringBuilder sb=new StringBuilder();
        String linie;
        while((linie=reader.readLine())!=null){
            sb.append(linie);
        }
        reader.close();
        return sb.toString();
    }
}