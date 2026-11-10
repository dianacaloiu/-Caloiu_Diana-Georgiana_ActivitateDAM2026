package com.example.seminar04;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ActivitateImagini extends AppCompatActivity {

    private final List<ImagineDomeniu> lista = new ArrayList<>();
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_activitate_imagini);

        ListView lv = findViewById(R.id.imagini);
        TextView tvIncarcare = findViewById(R.id.tvIncarcare);
        lv.setEmptyView(tvIncarcare);

        final String[] texte = {
                "Paracetamol - calmant",
                "Aspirină - calmant și antiinflamator",
                "Ibuprofen - antiinflamator",
                "Vitamina C - supliment",
                "Amoxicilină - antibiotic"
        };
        final String[] linkuriImagini = {
               " https://media.farmaciatei.ro/gallery/122870/medium/paracetamol-500-mg-20-comprimate-antibiotice-sa-8777.webp",
                "https://www.dottortili.com/cdn/shop/files/bayer-spa-aspirina-influenza-e-naso-chiuso-500-mg-30-mg-10-bustine-granulato-per-soluzione-orale-farmacia-dottor-tili-1213791096.jpg?v=1767140329&width=493",
                "https://media.farmaciatei.ro/gallery/105454/medium/ibuprofen-50-mg-g-crema-50-g-fiterman-pharma-9175.webp",
                "https://media.mnfcdn.net/store/products/big/webp/vitamina-c-max-1000mg-cpr-x-20-novolife-p438835754-xKY.jpg.webp",
                "https://cdn.contentspeed.ro/pfarma.websales.ro/cs-content/cs-photos/products/original/amoxicilina-antibiotice-500-mg-x-10-caps-500mg-an_159667_1_1525262230.jpg"
        };
        final String[] linkuriPagini = {
                "https://ro.wikipedia.org/wiki/Paracetamol",
                "https://ro.wikipedia.org/wiki/Acid_acetilsalicilic",
                "https://ro.wikipedia.org/wiki/Ibuprofen",
                "https://ro.wikipedia.org/wiki/Vitamina_C",
                "https://ro.wikipedia.org/wiki/Amoxicilin%C4%83"
        };


        executor.execute(() -> {
            List<Bitmap> imagini = new ArrayList<>();
            for (String linkImagine : linkuriImagini) {
                imagini.add(descarcaImagine(linkImagine));
            }


            handler.post(() -> {
                for (int i = 0; i < texte.length; i++) {
                    lista.add(new ImagineDomeniu(texte[i], imagini.get(i), linkuriPagini[i]));
                }
                ImagineAdapter adapter = new ImagineAdapter(this, R.layout.imagine_layout, lista);
                lv.setAdapter(adapter);
            });
        });

        lv.setOnItemClickListener((parent, view, position, id) -> {
            Intent it = new Intent(this, WebViewActivity.class);
            it.putExtra("link", lista.get(position).getLink());
            startActivity(it);
        });
    }

    private Bitmap descarcaImagine(String adresa) {
        HttpURLConnection con = null;
        try {
            URL url = new URL(adresa);
            con = (HttpURLConnection) url.openConnection();
            con.setConnectTimeout(8000);
            con.setReadTimeout(8000);

            con.setRequestProperty("User-Agent", "ActivitateDAM");
            InputStream is = con.getInputStream();
            Bitmap bitmap = BitmapFactory.decodeStream(is);
            is.close();
            return bitmap;
        } catch (Exception e) {
            Log.e("retea", "Eroare la descărcarea: " + adresa, e);
            return null;
        } finally {
            if (con != null) {
                con.disconnect();
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}