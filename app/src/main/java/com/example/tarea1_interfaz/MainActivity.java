package com.example.tarea1_interfaz;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    EditText txtNombre, txtEmpresa, txtProposito;
    Button btnRegistrar, btnSalida;
    ListView listaVisitas;

    ArrayList<String> visitas;
    ArrayAdapter<String> adapter;

    int posicionSeleccionada = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toast.makeText(this, "onCreate: La aplicación se está creando", Toast.LENGTH_SHORT).show();

        txtNombre = findViewById(R.id.txtNombre);
        txtEmpresa = findViewById(R.id.txtEmpresa);
        txtProposito = findViewById(R.id.txtProposito);
        btnRegistrar = findViewById(R.id.btnRegistrar);
        btnSalida = findViewById(R.id.btnSalida);
        listaVisitas = findViewById(R.id.listaVisitas);

        visitas = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, visitas);
        listaVisitas.setAdapter(adapter);

        btnRegistrar.setOnClickListener(v -> registrarVisita());
        btnSalida.setOnClickListener(v -> registrarSalida());

        // Seleccionar visita
        listaVisitas.setOnItemClickListener((parent, view, position, id) -> {

            posicionSeleccionada = position;

            String datos = visitas.get(position);
            String[] partes = datos.split(" - ");

            txtNombre.setText(partes[0]);
            txtEmpresa.setText(partes[1]);
            txtProposito.setText(partes[2]);

            mostrarAlerta("Visita seleccionada",
                    "Seleccionaste la visita registrada el " + partes[3] +
                            ". Ahora puedes registrar su salida.");
        });
    }

    private void registrarVisita() {

        if (posicionSeleccionada != -1) {
            mostrarAlerta("Aviso",
                    "Tienes una visita seleccionada. Primero registra la salida.");
            return;
        }

        String nombre = txtNombre.getText().toString();
        String empresa = txtEmpresa.getText().toString();
        String proposito = txtProposito.getText().toString();

        if (nombre.isEmpty() || empresa.isEmpty() || proposito.isEmpty()) {
            mostrarAlerta("Error", "Debe completar todos los campos");
            return;
        }

        String fechaHora = obtenerFechaHora();

        String registro = nombre + " - " + empresa + " - " + proposito + " - " + fechaHora;
        visitas.add(registro);

        adapter.notifyDataSetChanged();

        mostrarAlerta("Registro exitoso",
                "Visita registrada el " + fechaHora);

        limpiarCampos();
    }

    private void registrarSalida() {

        if (posicionSeleccionada == -1) {
            mostrarAlerta("Aviso", "Seleccione una visita primero");
            return;
        }

        visitas.remove(posicionSeleccionada);
        adapter.notifyDataSetChanged();

        mostrarAlerta("Salida registrada",
                "La visita ha sido retirada de la lista");

        posicionSeleccionada = -1;
        limpiarCampos();
    }

    private String obtenerFechaHora() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());
        return sdf.format(new Date());
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        new AlertDialog.Builder(this)
                .setTitle(titulo)
                .setMessage(mensaje)
                .setPositiveButton("OK", null)
                .show();
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtEmpresa.setText("");
        txtProposito.setText("");
    }

    // CICLO DE VIDA DEL ACTIVITY

    @Override
    protected void onStart() {
        super.onStart();
        Toast.makeText(this, "onStart: La app es visible", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        Toast.makeText(this, "onResume: La app está lista para usarse", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onPause() {
        super.onPause();
        Toast.makeText(this, "onPause: La app se está pausando", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onStop() {
        super.onStop();
        Toast.makeText(this, "onStop: La app ya no es visible", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Toast.makeText(this, "onRestart: La app se está reiniciando", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Toast.makeText(this, "onDestroy: La app se está cerrando", Toast.LENGTH_SHORT).show();
    }
}