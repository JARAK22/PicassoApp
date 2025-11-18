package com.example.picassoapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.squareup.picasso.Picasso;

public class MainActivity extends AppCompatActivity {


    ImageView ivLocal, ivUrl;
    Button btnCargarLocal, btnCargarUrl;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        ivLocal = findViewById(R.id.ivLocal);
        ivUrl = findViewById(R.id.ivUrl);
        btnCargarLocal = findViewById(R.id.btnCargarLocal);
        btnCargarUrl = findViewById(R.id.btnCargarUrl);

        btnCargarLocal.setOnClickListener(v -> {
            Picasso.get()
                    .load(R.drawable.alemania)
                    .placeholder(R.drawable.blanco)
                    .error(R.drawable.rojo)
                    .into(ivLocal);
        });

        btnCargarUrl.setOnClickListener(v -> {
            String url = "https://picsum.photos/300";
            Picasso.get()
                    .load(url)
                    .placeholder(R.drawable.blanco)
                    .error(R.drawable.rojo)
                    .into(ivUrl);
        });
    }
}