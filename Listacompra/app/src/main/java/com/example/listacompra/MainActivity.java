package com.example.listacompra;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    Spinner spinner;
    EditText edtNombre, edtCantidad;
    Button btnAgregar;
    ListView listView;

    ArrayList<item> lista;
    ShoppingListAdapter adaptador;

    String[] productos;

    int[] imagenes = {
            R.drawable.ic_manzana,
            R.drawable.ic_leche,
            R.drawable.ic_pan,
            R.drawable.ic_agua,
            R.drawable.ic_arroz
    };
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinner = findViewById(R.id.spinnerProductos);
        edtNombre = findViewById(R.id.edtNombre);
        edtCantidad = findViewById(R.id.edtCantidad);
        btnAgregar = findViewById(R.id.btnAgregar);
        listView = findViewById(R.id.listViewCompra);

        lista = new ArrayList<>();

        productos = getResources().getStringArray(R.array.productos);

        SpinnerAdapter spinnerAdapter =
                new SpinnerAdapter(this, productos, imagenes);

        spinner.setAdapter(spinnerAdapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view,
                                       int position, long id) {

                edtNombre.setText(productos[position]);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        adaptador = new ShoppingListAdapter(this, lista);
        listView.setAdapter(adaptador);

        btnAgregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                agregarProducto();
            }
        });

        registerForContextMenu(listView);
    }

    private void agregarProducto() {

        String nombre = edtNombre.getText().toString().trim();
        String textoCantidad = edtCantidad.getText().toString().trim();

        if (nombre.isEmpty() || textoCantidad.isEmpty()) {
            Toast.makeText(this, R.string.fill_fields,
                    Toast.LENGTH_SHORT).show();
            return;
        }

        int cantidad = Integer.parseInt(textoCantidad);

        if (cantidad <= 0) {
            Toast.makeText(this, R.string.invalid_quantity,
                    Toast.LENGTH_SHORT).show();
            return;
        }

        int posicion = spinner.getSelectedItemPosition();

        item item = new item(nombre, cantidad, imagenes[posicion]);

        lista.add(item);

        adaptador.notifyDataSetChanged();

        edtNombre.setText("");
        edtCantidad.setText("1");

        Toast.makeText(this, R.string.product_added,
                Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
                                    ContextMenu.ContextMenuInfo menuInfo) {

        super.onCreateContextMenu(menu, v, menuInfo);

        menu.setHeaderTitle(R.string.context_menu);

        menu.add(0, 1, 0, R.string.add);
        menu.add(0, 2, 1, R.string.delete);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {

        AdapterView.AdapterContextMenuInfo info =
                (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();

        if (item.getItemId() == 1) {

            agregarProducto();
            return true;

        } else if (item.getItemId() == 2) {

            lista.remove(info.position);
            adaptador.notifyDataSetChanged();

            Toast.makeText(this, R.string.product_deleted,
                    Toast.LENGTH_SHORT).show();

            return true;
        }

        return super.onContextItemSelected(item);
    }
}
