package com.example.seminar09;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ActivitateVreme extends AppCompatActivity {

    private static final String API_KEY = "CHEIE";

    private static final String BAZA = "https://dataservice.accuweather.com";

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_activitate_vreme);

        EditText etOras = findViewById(R.id.etOras);
        Spinner spZile = findViewById(R.id.spZile);
        Button btnCauta = findViewById(R.id.btnCauta);
        TextView tvRezultat = findViewById(R.id.tvRezultat);

        btnCauta.setOnClickListener(v -> {
            String oras = etOras.getText().toString().trim();
            if (oras.isEmpty()) {
                Toast.makeText(this, getString(R.string.completeaza_oras), Toast.LENGTH_SHORT).show();
                return;
            }


            String metoda = spZile.getSelectedItemPosition() == 0 ? "1day" : "5day";

            tvRezultat.setText(R.string.se_incarca);

            executor.execute(() -> {
                try {
                    String adresaOras = BAZA + "/locations/v1/cities/search?q=" + URLEncoder.encode(oras, "UTF-8");
                    String raspunsOras = cerere(adresaOras);

                    JSONArray vector = new JSONArray(raspunsOras);
                    if (vector.length() == 0) {
                        handler.post(() -> tvRezultat.setText(R.string.oras_negasit));
                        return;
                    }
                    JSONObject obiect = vector.getJSONObject(0);
                    String cheieOras = obiect.getString("Key");
                    Log.d("vreme", "Cheia orasului: " + cheieOras);


                    String adresaVreme = BAZA + "/forecasts/v1/daily/" + metoda + "/" + cheieOras + "?metric=true";
                    String raspunsVreme = cerere(adresaVreme);

                    JSONObject radacina = new JSONObject(raspunsVreme);
                    JSONArray zile = radacina.getJSONArray("DailyForecasts");

                    StringBuilder text = new StringBuilder();
                    text.append(getString(R.string.cod_oras, cheieOras)).append("\n");

                    for (int i = 0; i < zile.length(); i++) {
                        JSONObject zi = zile.getJSONObject(i);
                        String data = zi.getString("Date").substring(0, 10);
                        JSONObject temperatura = zi.getJSONObject("Temperature");
                        double min = temperatura.getJSONObject("Minimum").getDouble("Value");
                        double max = temperatura.getJSONObject("Maximum").getDouble("Value");
                        text.append(getString(R.string.rand_vreme, data, min, max)).append("\n");
                    }

                    handler.post(() -> tvRezultat.setText(text.toString()));

                } catch (Exception e) {
                    Log.e("vreme", "Eroare la apel sau la parsare", e);
                    handler.post(() -> tvRezultat.setText(getString(R.string.eroare_retea) + "\n" + e.getMessage()));
                }
            });
        });
    }

    private String cerere(String adresa) throws IOException {
        String cheie = API_KEY.trim();
        String[] moduri = {"parametru", "bearer", "header"};
        String ultimaEroare = "";

        for (String mod : moduri) {
            String adresaFinala = adresa;
            if (mod.equals("parametru")) {
                adresaFinala = adresa + (adresa.contains("?") ? "&" : "?") + "apikey=" + cheie;
            }

            HttpURLConnection conn = null;
            try {
                conn = (HttpURLConnection) new URL(adresaFinala).openConnection();
                conn.setConnectTimeout(8000);
                conn.setReadTimeout(8000);
                if (mod.equals("bearer")) {
                    conn.setRequestProperty("Authorization", "Bearer " + cheie);
                } else if (mod.equals("header")) {
                    conn.setRequestProperty("Authorization", cheie);
                }

                int cod = conn.getResponseCode();
                if (cod == 200) {
                    return citeste(conn.getInputStream());
                }

                ultimaEroare = "Cod HTTP " + cod + " (mod: " + mod + "): " + citeste(conn.getErrorStream());
                Log.w("vreme", ultimaEroare);

                if (cod != 401 && cod != 403) {
                    break;
                }
            } finally {
                if (conn != null) {
                    conn.disconnect();
                }
            }
        }
        throw new IOException(ultimaEroare + " | lungime cheie: " + cheie.length());
    }

    private String citeste(InputStream is) throws IOException {
        if (is == null) {
            return "";
        }
        BufferedReader reader = new BufferedReader(new InputStreamReader(is));
        StringBuilder builder = new StringBuilder();
        String linie;
        while ((linie = reader.readLine()) != null) {
            builder.append(linie);
        }
        reader.close();
        return builder.toString();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}