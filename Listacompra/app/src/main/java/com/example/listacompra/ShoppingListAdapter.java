package com.example.listacompra;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
public class ShoppingListAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<item> lista;

    public ShoppingListAdapter(Context context, ArrayList<item> lista) {
        this.context = context;
        this.lista = lista;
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
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        LayoutInflater inflater = LayoutInflater.from(context);

        View vista = inflater.inflate(R.layout.item_shopping, null);

        ImageView imagen = vista.findViewById(R.id.imgProducto);
        TextView nombre = vista.findViewById(R.id.txtNombre);
        TextView cantidad = vista.findViewById(R.id.txtCantidad);
        Button eliminar = vista.findViewById(R.id.btnEliminar);

        item item = lista.get(position);

        imagen.setImageResource(item.getImagen());
        nombre.setText(item.getNombre());
        cantidad.setText(context.getString(R.string.quantity) + ": " + item.getCantidad());

        eliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                lista.remove(position);
                notifyDataSetChanged();
            }
        });

        return vista;
    }
}
