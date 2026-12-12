package com.example.pregatiretest;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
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
    private static final String URL_FISIER="https://raw.githubusercontent.com/dianacaloiu/-Caloiu_Diana-Georgiana_ActivitateDAM2026/refs/heads/main/customers.txt";

    private TextView tvRezultat;
    private List<Client> lista=new ArrayList<>();
    private Executor executor= Executors.newSingleThreadExecutor();
    private Handler handler=new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

    tvRezultat=findViewById(R.id.caloiu_diana_tv_rezultat);

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu){
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.caloiu_diana_menu_incarca_fisier) {
            incarcaFisier();
            return true;
        } else if (id == R.id.caloiu_diana_menu_salveaza) {
            salveazaDate();
            return true;
        } else if (id == R.id.caloiu_diana_menu_incarca_date) {
            incarcaDate();
            return true;
        } else if (id == R.id.caloiu_diana_menu_statistica) {
            startActivity(new Intent(MainActivity.this, StatisticaActivity.class));
            return true;
        } else if (id == R.id.caloiu_diana_menu_despre) {
            startActivity(new Intent(MainActivity.this, DespreActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void incarcaFisier(){
        executor.execute(new Runnable() {
            @Override
            public void run() {
                final List<Client> noua=new ArrayList<>();
                String eroare=null;
                try{
                    String json=descarcaText(URL_FISIER);
                    JSONObject radacina=new JSONObject(json);
                    JSONArray vector=radacina.getJSONArray("clienti");

                    for (int i=0; i<vector.length();i++){
                        JSONObject obj=vector.getJSONObject(i);
                        Client c = new Client(
                         obj.getString("Nume"),
                         obj.getString("DataContract"),
                         obj.getString("TipAbonament"),
                         obj.getDouble("Pret"),
                         obj.getString("Extraoptiuni"));
                    noua.add(c);
                    }
                }catch(Exception e){
                    eroare="Eroare: "+ e.getMessage();
                }

                final String mesajEroare=eroare;
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        if(mesajEroare!=null){
                            Toast.makeText(MainActivity.this, mesajEroare, Toast.LENGTH_LONG).show();
                        }  else{
                            lista.clear();
                            lista.addAll(noua);
                            Toast.makeText(MainActivity.this, getString(R.string.toast_incarcate)+" "+lista.size(), Toast.LENGTH_SHORT).show();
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
        ClientDAO dao=ClientDatabase.getInstance(this).clientDAO();
        dao.deleteAll();
        dao.insertAll(lista);
        Toast.makeText(this, getString(R.string.toast_salvate)+" "+lista.size(), Toast.LENGTH_SHORT).show();
    }

    private void incarcaDate(){
        List<Client> dinBaza=ClientDatabase.getInstance(this).clientDAO().getOrdonat();
        StringBuilder sb=new StringBuilder();
        for(Client c : dinBaza){
            sb.append(c.toString()).append("\n\n");
        }
        tvRezultat.setText(sb.toString());
    }

    private String descarcaText(String adresa) throws IOException{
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