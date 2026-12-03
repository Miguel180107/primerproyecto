package com.example.listacompra;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class SpinnerAdapter extends BaseAdapter {

    private Context context;
    private String[] nombres;
    private int[] imagenes;

    public SpinnerAdapter(Context context, String[] nombres, int[] imagenes) {
        this.context = context;
        this.nombres = nombres;
        this.imagenes = imagenes;
    }

    @Override
    public int getCount() {
        return nombres.length;
    }

    @Override
    public Object getItem(int position) {
        return nombres[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        return crearVista(position, parent);
    }

    @Override
    public View getDropDownView(int position, View convertView, ViewGroup parent) {
        return crearVista(position, parent);
    }

    private View crearVista(int position, ViewGroup parent) {

        LayoutInflater inflater = LayoutInflater.from(context);

        View vista = inflater.inflate(R.layout.item_spinner, parent, false);

        ImageView imagen = vista.findViewById(R.id.imgSpinner);
        TextView nombre = vista.findViewById(R.id.txtSpinner);

        imagen.setImageResource(imagenes[position]);
        nombre.setText(nombres[position]);

        return vista;
    }
}