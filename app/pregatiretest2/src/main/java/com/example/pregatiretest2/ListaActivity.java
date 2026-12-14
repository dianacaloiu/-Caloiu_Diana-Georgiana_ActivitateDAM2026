package com.example.pregatiretest2;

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

    private List<Film> lista;
    private FilmAdapter adapter;
    private FilmDAO dao;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista);

        dao = FilmDatabase.getInstance(this).filmDAO();
        lista = new ArrayList<>(dao.getAll());

        ListView lv = findViewById(R.id.caloiu_diana_lv_filme);
        adapter = new FilmAdapter(this, lista);
        lv.setAdapter(adapter);

        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent = new Intent(ListaActivity.this, EditareActivity.class);
                intent.putExtra("id", lista.get(position).getId());
                startActivityForResult(intent, 1);
            }
        });


        lv.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                Film f = lista.get(position);
                dao.delete(f);
                lista.remove(position);
                adapter.notifyDataSetChanged();
                Toast.makeText(ListaActivity.this, R.string.toast_sters, Toast.LENGTH_SHORT).show();
                return true;
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data){
        super.onActivityResult(requestCode,resultCode,data);
        if(requestCode==1 && resultCode==RESULT_OK){
            lista.clear();
            lista.addAll(dao.getAll());
            adapter.notifyDataSetChanged();
        }
    }
}