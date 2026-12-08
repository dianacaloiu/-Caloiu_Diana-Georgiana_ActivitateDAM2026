package com.example.seminar04;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@SuppressWarnings("deprecation")
public class ActivitateLista extends AppCompatActivity {

    private final ArrayList<Medicament> lista = new ArrayList<>();
    private MedicamentAdapter adapter;
    private MedicamentDao dao;

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler handler = new Handler(Looper.getMainLooper());

    private final ActivityResultLauncher<Intent> launcherEdit = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Bundle b = result.getData().getExtras();
                    if (b == null) return;

                    Medicament nou = (Medicament) b.getParcelable(ActivitateMedicament.KEY_MEDICAMENT);
                    int poz = b.getInt(ActivitateMedicament.KEY_POZITIE, -1);

                    if (nou != null && poz >= 0 && poz < lista.size()) {
                        Medicament existent = lista.get(poz);
                        existent.setDenumire(nou.getDenumire());
                        existent.setPret(nou.getPret());
                        existent.setCuReteta(nou.isCuReteta());
                        existent.setTipUtilizare(nou.getTipUtilizare());
                        existent.setDisponibil(nou.isDisponibil());
                        adapter.notifyDataSetChanged();

                        executor.execute(() -> dao.update(existent));
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_activitate_lista);

        dao = MedicamenteDatabase.getInstance(this).medicamentDao();

        ListView lv = findViewById(R.id.lvMedicamente);
        TextView tvGol = findViewById(R.id.tvGol);
        EditText etCauta = findViewById(R.id.etCauta);
        Button btnCauta = findViewById(R.id.btnCauta);
        lv.setEmptyView(tvGol);

        adapter = new MedicamentAdapter(lista, this, R.layout.item_medicament);
        lv.setAdapter(adapter);

        incarca("");

        btnCauta.setOnClickListener(v -> incarca(etCauta.getText().toString().trim()));


        lv.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(this, ActivitateMedicament.class);
            intent.putExtra(ActivitateMedicament.KEY_MEDICAMENT, lista.get(position));
            intent.putExtra(ActivitateMedicament.KEY_POZITIE, position);
            launcherEdit.launch(intent);
        });


        lv.setOnItemLongClickListener((parent, view, position, id) -> {
            Medicament m = lista.get(position);
            lista.remove(position);
            adapter.notifyDataSetChanged();
            executor.execute(() -> dao.delete(m));
            return true;
        });
    }

    private void incarca(String text) {
        executor.execute(() -> {
            List<Medicament> rezultat = text.isEmpty() ? dao.getAll() : dao.cautaDupaDenumire(text);
            handler.post(() -> {
                lista.clear();
                lista.addAll(rezultat);
                adapter.notifyDataSetChanged();
            });
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}