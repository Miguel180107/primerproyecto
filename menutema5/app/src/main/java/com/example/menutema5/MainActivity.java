package com.example.menutema5;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.appbar.MaterialToolbar;

public class MainActivity extends AppCompatActivity {

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            EdgeToEdge.enable(this);
            setContentView(R.layout.activity_main);

            // Asociamos el menú contextual al TextView
            TextView etiqueta = findViewById(R.id.textview);
            registerForContextMenu(etiqueta);
        }

        // ---- MENÚ DE OPCIONES (barra superior) ----
        @Override
        public boolean onCreateOptionsMenu(Menu menu) {
            getMenuInflater().inflate(R.menu.options_menu, menu);
            return true;
        }

        @Override
        public boolean onOptionsItemSelected(@NonNull MenuItem item) {
            int id = item.getItemId();
            if (id == R.id.action_refrescar) {
                Toast.makeText(this, "Refrescando...", Toast.LENGTH_SHORT).show();
                return true;
            } else if (id == R.id.action_ajustes) {
                Toast.makeText(this, "Ajustes...", Toast.LENGTH_SHORT).show();
                return true;
            } else if (id == R.id.action_info) {
                Toast.makeText(this, "Información", Toast.LENGTH_SHORT).show();
                return true;
            } else if (id == R.id.action_acercade) {
                Toast.makeText(this, "Acerca de...", Toast.LENGTH_SHORT).show();
                return true;
            }
            return super.onOptionsItemSelected(item);
        }

        // ---- MENÚ CONTEXTUAL (pulsación larga) ----
        @Override
        public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
            super.onCreateContextMenu(menu, v, menuInfo);
            MenuInflater inflater = getMenuInflater();
            inflater.inflate(R.menu.options_menu, menu);
        }

        @Override
        public boolean onContextItemSelected(@NonNull MenuItem item) {
            int id = item.getItemId();
            if (id == R.id.action_refrescar) {
                Toast.makeText(this, "Refrescando desde contextual...", Toast.LENGTH_SHORT).show();
                return true;
            } else if (id == R.id.action_ajustes) {
                Toast.makeText(this, "Ajustes desde contextual...", Toast.LENGTH_SHORT).show();
                return true;
            } else if (id == R.id.action_info) {
                Toast.makeText(this, "Información desde contextual", Toast.LENGTH_SHORT).show();
                return true;
            } else if (id == R.id.action_acercade) {
                Toast.makeText(this, "Acerca de desde contextual...", Toast.LENGTH_SHORT).show();
                return true;
            } else {
                return super.onContextItemSelected(item);
            }
        }
    }