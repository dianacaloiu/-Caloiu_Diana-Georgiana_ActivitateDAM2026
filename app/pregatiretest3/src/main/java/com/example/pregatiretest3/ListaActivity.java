package com.example.pregatiretest3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class ListaActivity extends AppCompatActivity {
    private List<Sarcina> lista;
    private SarcinaAdapter adapter;
    private SarcinaDAO dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista);

        dao=SarcinaDatabase.getInstance(this).sarcinaDAO();
        lista=new ArrayList<>(dao.getAll());

        ListView lv=findViewById(R.id.caloiu_diana_lv_sarcini);
        adapter=new SarcinaAdapter(this, lista);
        lv.setAdapter(adapter);

        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent=new Intent(ListaActivity.this, EditareActivity.class);
                intent.putExtra("id", lista.get(position).getId());
                startActivityForResult(intent,1);
            }
        });

        lv.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                Sarcina s=lista.get(position);
                dao.delete(s);
                lista.remove(position);
                adapter.notifyDataSetChanged();
                Toast.makeText(ListaActivity.this, R.string.toast_sters, Toast.LENGTH_SHORT).show();
                return true;
            }
        });

    }
}