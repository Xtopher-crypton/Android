package com.example.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ImageView imageview;
    Button b;
    EditText Peso, Altura;
    double calculoImc = 0;
    TextView tv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        imageview=findViewById(R.id.imageView);
        b = findViewById(R.id.b);
        Peso = findViewById(R.id.edPeso);
        Altura = findViewById(R.id.edAltura);

        b.setOnClickListener( v -> {
            Intent i = new Intent(getApplicationContext(), MainActivity2.class);
            String pesoStr = Peso.getText().toString();
            String alturaStr = Altura.getText().toString();

            i.putExtra("peso",pesoStr);
            i.putExtra("altura",alturaStr);
            startActivity(i);
        });
    }
}