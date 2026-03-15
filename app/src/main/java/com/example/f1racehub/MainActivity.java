package com.example.f1racehub;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView title = findViewById(R.id.title);
        View redLine = findViewById(R.id.redLine);
        ImageView car = findViewById(R.id.car);

        // animación del título
        title.animate()
                .alpha(1)
                .setDuration(1200)
                .start();

        // animación de la línea roja
        redLine.animate()
                .alpha(1)
                .setDuration(1200)
                .setStartDelay(500)
                .start();

        // animación del carro
        car.setTranslationX(-1000);

        car.animate()
                .translationX(1000)
                .setDuration(3000)
                .setStartDelay(800)
                .start();

        new android.os.Handler().postDelayed(() -> {

            android.content.Intent intent =
                    new android.content.Intent(MainActivity.this, RegisterActivity.class);

            startActivity(intent);

        }, 3500);
    }


}
