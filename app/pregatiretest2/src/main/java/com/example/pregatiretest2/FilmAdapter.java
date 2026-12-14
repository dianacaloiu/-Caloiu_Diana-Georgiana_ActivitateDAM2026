package com.example.pregatiretest2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

public class FilmAdapter extends BaseAdapter {
    private Context ctx;
    private List<Film> lista;

    public FilmAdapter(Context ctx, List<Film> lista){
        this.ctx=ctx;
        this.lista=lista;
    }


    @Override
    public int getCount() {
        return lista.size();
    }

    @Override
    public Object getItem(int position) {
        return lista.get(position);
    }

    @Override
    public long getItemId(int position) {
        return lista.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if(convertView==null){
            convertView= LayoutInflater.from(ctx).inflate(R.layout.item_film, parent, false);
        }
        TextView tvTitlu=convertView.findViewById(R.id.caloiu_diana_tv_titlu);
        TextView tvDetalii=convertView.findViewById(R.id.caloiu_diana_tv_detalii);

        Film f=lista.get(position);
        String stare=f.isVazut()? ctx.getString(R.string.vazut):ctx.getString(R.string.nevazut);

        tvTitlu.setText(f.getTitlu()+" ("+f.getAn()+")");
        tvDetalii.setText(f.getRegizor()+" | "+f.getGen()+" | "+stare);
        return convertView;
    }
}
