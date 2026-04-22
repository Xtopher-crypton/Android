package com.example.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
//        Button b = new Button(this);
//        b.setText("asdf");
//        setContentView(b);
//        getString(R.string.app_name);

        b = findViewById(R.id.button);
        b.setOnClickListener(v -> {
                Intent i = new Intent(getApplicationContext(),ActivityB.class);
                startActivity(i);

        });
    }
}