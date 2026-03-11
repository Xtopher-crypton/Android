package com.example.myapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    int contador = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
//        Button b = new Button(this);
//        b.setText("nfdjewbn");
//        setContentView(b);
//        getString(R.string.app_name);

        TextView tv = findViewById(R.id.tv);
        Button b = findViewById(R.id.button);
        b.setOnClickListener( v -> {
            contador++;
            Random random = new Random();
            int r = random.nextInt();
            tv.setText(Integer.toString(contador));
        });
    }
}