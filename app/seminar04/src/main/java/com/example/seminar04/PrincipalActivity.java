package com.example.seminar04;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@SuppressWarnings("deprecation")
public class PrincipalActivity extends AppCompatActivity {
    private TextView tvRezultat;
    private final ArrayList<Medicament> lista = new ArrayList<>();

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler handler = new Handler(Looper.getMainLooper());

    private final ActivityResultLauncher<Intent> launcher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Bundle bundle = result.getData().getExtras();
                    if (bundle == null) return;

                    Medicament m = (Medicament) bundle.getParcelable(ActivitateMedicament.KEY_MEDICAMENT);
                    if (m != null) {
                        lista.add(m);
                        actualizeazaText();
                        Toast.makeText(this, "Adăugat: " + m.getDenumire(), Toast.LENGTH_LONG).show();
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_principal);

        tvRezultat = findViewById(R.id.tvRezultat);
        Button btnAdauga = findViewById(R.id.btnAdauga);
        Button btnAdaugaAI = findViewById(R.id.btnAdaugaAI);
        Button btnLista = findViewById(R.id.btnLista);
        Button btnImagini = findViewById(R.id.btnImagini);

        btnAdauga.setOnClickListener(v ->
                launcher.launch(new Intent(this, ActivitateMedicament.class)));
        btnAdaugaAI.setOnClickListener(v ->
                launcher.launch(new Intent(this, ActivitateMedicamentAi.class)));

        btnLista.setOnClickListener(v ->
                startActivity(new Intent(this, ActivitateLista.class)));

        btnImagini.setOnClickListener(v ->
                startActivity(new Intent(this, ActivitateImagini.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        executor.execute(() -> {
            List<Medicament> dinBaza = MedicamenteDatabase.getInstance(this).medicamentDao().getAll();
            handler.post(() -> {
                lista.clear();
                lista.addAll(dinBaza);
                actualizeazaText();
            });
        });
    }

    private void actualizeazaText() {
        tvRezultat.setText("Medicamente în listă: " + lista.size());
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}