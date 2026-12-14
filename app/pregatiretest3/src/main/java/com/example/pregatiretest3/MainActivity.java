package com.example.pregatiretest3;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {
    private static final String URL = "https://jsonplaceholder.typicode.com/todos";

    private List<Sarcina> lista=new ArrayList<>();
    private Executor executor= Executors.newSingleThreadExecutor();
    private Handler handler=new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnIncarca=findViewById(R.id.caloiu_diana_btn_incarca);
        Button btnSalveaza=findViewById(R.id.caloiu_diana_btn_salveaza_date);
        Button btnLista=findViewById(R.id.caloiu_diana_btn_lista);
        Button btnNefinalizate=findViewById(R.id.caloiu_diana_btn_nefinalizate);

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

        btnNefinalizate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int nr=SarcinaDatabase.getInstance(MainActivity.this).sarcinaDAO().nrNefinalizate();
                Toast.makeText(MainActivity.this, getString(R.string.toast_nefinalizate)+" "+ nr, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void incarcaFisier(){
        executor.execute(new Runnable() {
            @Override
            public void run() {
                final List<Sarcina> noua=new ArrayList<>();
                String eroare=null;
                try{
                    String json=descarcaText(URL);
                    JSONArray vector=new JSONArray(json);

                    for(int i=0; i<vector.length();i++){
                        JSONObject obj=vector.getJSONObject(i);
                        Sarcina s=new Sarcina(
                                obj.getInt("id"),
                                obj.getInt("userId"),
                                obj.getString("title"),
                                obj.getBoolean("completed"),
                                0f);
                        noua.add(s);
                    }
                }catch (Exception e){
                    eroare="Eroare: "+e.getMessage();
                }

                final String mesajEroare=eroare;
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        if(mesajEroare!=null){
                            Toast.makeText(MainActivity.this, mesajEroare, Toast.LENGTH_SHORT).show();
                        }else{
                            lista.clear();
                            lista.addAll(noua);
                            Toast.makeText(MainActivity.this, getString(R.string.toast_incarcate)+ " "+lista.size(), Toast.LENGTH_SHORT).show();
                        }

                    }
                });
            }
        });
    }

    private void salveazaDate(){
        if(lista.isEmpty()){
            Toast.makeText(this, R.string.toast_lista_goala, Toast.LENGTH_SHORT).show();
            return;
        }
        SarcinaDatabase.getInstance(this).sarcinaDAO().insertAll(lista);
        Toast.makeText(this, getString(R.string.toast_salvate)+" "+lista.size(), Toast.LENGTH_SHORT).show();
    }

    private String descarcaText(String adresa)throws IOException{
        HttpURLConnection conexiune=(HttpURLConnection) new URL(adresa).openConnection();
        BufferedReader reader=new BufferedReader(new InputStreamReader(conexiune.getInputStream()));
        StringBuilder sb=new StringBuilder();
        String linie;
        while((linie=reader.readLine())!=null){
            sb.append(linie);
        }
        reader.close();
        conexiune.disconnect();
        return sb.toString();
    }
}