package com.fic.imcapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import android.graphics.PorterDuff;

public class MainActivity extends AppCompatActivity {

    private EditText etPeso, etAltura;
    private Button btnCalcular;
    private TextView tvResultado;
    private ProgressBar progressIMC;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etPeso = findViewById(R.id.etPeso);
        etAltura = findViewById(R.id.etAltura);
        btnCalcular = findViewById(R.id.btnCalcular);
        tvResultado = findViewById(R.id.tvResultado);
        progressIMC = findViewById(R.id.progressIMC);


        btnCalcular.setOnClickListener(view -> calcularIMC());
    }

    private void calcularIMC() {
        String pesoStr = etPeso.getText().toString();
        String alturaStr = etAltura.getText().toString();

        if (pesoStr.isEmpty() || alturaStr.isEmpty()) {
            Toast.makeText(this, "Por favor ingresa peso y altura", Toast.LENGTH_SHORT).show();
            return;
        }

        float peso = Float.parseFloat(pesoStr);
        float altura = Float.parseFloat(alturaStr);

        if (altura <= 0) {
            Toast.makeText(this, "La altura debe ser mayor a 0", Toast.LENGTH_SHORT).show();
            return;
        }

        float imc = peso / (altura * altura);

        String estado;
        int color;
        if (imc < 18.5) {
            estado = "Bajo peso";
            color = getResources().getColor(android.R.color.holo_blue_light);
        } else if (imc < 25) {
            estado = "Normal";
            color = getResources().getColor(android.R.color.holo_green_light);
        } else if (imc < 30) {
            estado = "Sobrepeso";
            color = getResources().getColor(android.R.color.holo_orange_light);
        } else {
            estado = "Obesidad";
            color = getResources().getColor(android.R.color.holo_red_light);
        }


        String resultado = String.format("IMC: %.2f\nEstado: %s", imc, estado);
        tvResultado.setText(resultado);


        int progreso = (int) Math.min(imc, 40);
        progressIMC.setProgress(progreso);
        progressIMC.getProgressDrawable().setColorFilter(color, PorterDuff.Mode.SRC_IN);
    }
}
