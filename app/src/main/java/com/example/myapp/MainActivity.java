package com.example.myapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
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

        EditText edmin, edmax;
        TextView tv = findViewById(R.id.tv);
        Button b = findViewById(R.id.button);
        edmin=findViewById(R.id.edMin);
        edmax=findViewById(R.id.edMax);
        b.setOnClickListener( v -> {
            String minStr=edmin.getText().toString();
            String maxStr=edmax.getText().toString();
            if (minStr.isEmpty()){
                edmin.setError("Informe o valor minimo");
                return;
            }
            if (maxStr.isEmpty()){
                edmax.setError("informe o valor maximo");
                return;
            }


            int min = Integer.parseInt(minStr);
            int max =Integer.parseInt(maxStr);
            Random random = new Random();
            int r = random.nextInt(min,max);
            tv.setText(Integer.toString(r));

        });
    }
}