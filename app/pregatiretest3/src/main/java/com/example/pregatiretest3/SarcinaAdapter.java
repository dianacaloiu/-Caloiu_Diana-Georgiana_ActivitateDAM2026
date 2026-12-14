package com.example.pregatiretest3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

public class SarcinaAdapter extends BaseAdapter {
    private Context ctx;
    private List<Sarcina> lista;

    public SarcinaAdapter(Context ctx, List<Sarcina>lista){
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
            convertView= LayoutInflater.from(ctx).inflate(R.layout.item_sarcina, parent, false);
        }

        TextView tvTitlu=convertView.findViewById(R.id.caloiu_diana_tv_titlu);
        TextView tvDetalii=convertView.findViewById(R.id.caloiu_diana_tv_detaliii);

        Sarcina s= lista.get(position);
        String stare=s.isCompleted()? ctx.getString(R.string.completat): ctx.getString(R.string.nefinalizata);

        tvTitlu.setText(s.getTitle());
        tvDetalii.setText("#"+s.getId()+"| utilizator "+s.getUserId()+" | "+stare+"| prioritate "+s.getPrioritate());
        return convertView;
    }
}
