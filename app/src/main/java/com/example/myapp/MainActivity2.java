package com.example.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {
    TextView tvResultado, tvImc;
    ImageView img;
    double calculoImc = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        tvResultado=findViewById(R.id.tvResultado);
        tvImc=findViewById(R.id.tvIMC);
        img=findViewById(R.id.img);
        Intent i = getIntent();
        Bundle b = i.getExtras();
        String alturaStr = b.getString("altura");
        String  pesoStr= b.getString("peso");

        float edPeso = Float.parseFloat(pesoStr);
        float edAltura = Float.parseFloat(alturaStr);
        float IMC = (edPeso / (edAltura * edAltura));

        tvResultado.setText(String.format("IMC: %.2f", IMC));
        if (IMC < 18.5){
            tvImc.setText("Abaixo do Peso");
            img.setImageResource(R.drawable.abaixopeso);
        } else if (IMC >= 18.5 && IMC <= 24.9 ) {
            tvImc.setText("Peso Normal");
            img.setImageResource(R.drawable.normal);
        } else if (IMC >= 25 && IMC <= 29.9) {
            tvImc.setText("Sobrepeso");
            img.setImageResource(R.drawable.sobrepeso);
        } else if (IMC >= 30 && IMC <= 34.9) {
            tvImc.setText("Obesidade de 1° Grau");
            img.setImageResource(R.drawable.obesidade1);
        }else if (IMC >= 35 && IMC <= 39.9) {
            tvImc.setText("Obesidade de 2° Grau");
            img.setImageResource(R.drawable.obesidade2);
        }else {
            tvImc.setText("Obesidade de 3° Grau");
            img.setImageResource(R.drawable.obesidade3);
        }
    }
}