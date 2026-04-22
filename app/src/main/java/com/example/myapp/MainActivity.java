package com.example.myapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button b;
    EditText edPeso, edAltura;
    double calculoImc = 0;
    TextView tv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        b = findViewById(R.id.b);
        tv = findViewById(R.id.Calculo);
        edPeso = findViewById(R.id.edPeso);
        edAltura = findViewById(R.id.edAltura);

        b.setOnClickListener( v -> {
            if(edPeso.getText().toString().trim().isEmpty()){
                edPeso.setError("Informe o peso");
                edPeso.requestFocus();
                return;
            }

            if(edAltura.getText().toString().trim().isEmpty()) {
                edAltura.setError("Informe a altura máxima");
                edAltura.requestFocus();
                return;
            }

            double peso = Double.parseDouble(edPeso.getText().toString());
            double altura = Double.parseDouble(edAltura.getText().toString());

            calculoImc = peso / (altura * altura);

            tv.setText("Seu IMC é: " + calculoImc);

        });
    }
}