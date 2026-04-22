package com.example.myapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    Button buttonVoltar, buttonAvancar;
    ImageView imageView;
    Integer imagens[] = new Integer[]{
            R.drawable.cachorro,
            R.drawable.patinho,
            R.drawable.porquinho,
            R.drawable.gardem,
            R.drawable.happy
    };

    int posicao=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        getString(R.string.app_name);

        buttonVoltar=findViewById(R.id.buttonVoltar);
        buttonAvancar=findViewById(R.id.buttonAvancar);
        imageView = findViewById(R.id.imageView);

        buttonAvancar.setOnClickListener(v -> {
            imageView.setImageResource(imagens[posicao]);
            posicao++;
            if(posicao >= 5){
                posicao=0;
            }
        });

        buttonVoltar.setOnClickListener(v -> {
            posicao--;
            if(posicao < 0){
                posicao=imagens.length-1;
            }
            imageView.setImageResource(imagens[posicao]);

        });


    }
}