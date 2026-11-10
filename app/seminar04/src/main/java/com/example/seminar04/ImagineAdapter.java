package com.example.seminar04;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class ImagineAdapter extends BaseAdapter {
    private Context ctx;
    private int resursaLayout;
    private List<ImagineDomeniu> lista;

    public ImagineAdapter(Context ctx, int resursaLayout, List<ImagineDomeniu> lista) {
        this.ctx = ctx;
        this.resursaLayout = resursaLayout;
        this.lista = lista;
    }

    @Override
    public int getCount() {
        return lista.size();
    }

    @Override
    public Object getItem(int i) {
        return lista.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        LayoutInflater inflater = LayoutInflater.from(ctx);
        View v = inflater.inflate(resursaLayout, viewGroup, false);

        ImageView imagineIV = v.findViewById(R.id.imagineIV);
        TextView textTV = v.findViewById(R.id.textTV);

        ImagineDomeniu element = (ImagineDomeniu) getItem(i);
        textTV.setText(element.getTextAfisat());

        Bitmap bitmap = element.getImagine();
        if (bitmap != null) {
            imagineIV.setImageBitmap(bitmap);
        } else {
            imagineIV.setImageResource(android.R.drawable.ic_menu_gallery);
        }
        return v;
    }
}