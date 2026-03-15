package com.example.f1racehub;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Button;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

public class SuccessActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_success);

        TextView nameResult = findViewById(R.id.nameResult);
        TextView countryResult = findViewById(R.id.countryResult);
        TextView teamResult = findViewById(R.id.teamResult);

        String name = getIntent().getStringExtra("name");
        String country = getIntent().getStringExtra("country");
        String team = getIntent().getStringExtra("team");
        ImageView teamLogo = findViewById(R.id.teamLogo);

        nameResult.setText("Nombre: " + name);
        countryResult.setText("País: " + country);
        teamResult.setText("Equipo favorito: " + team);

        if ("Ferrari".equals(team)) {
            teamLogo.setImageResource(R.drawable.ferrari);
        } else if ("Red Bull".equals(team)) {
            teamLogo.setImageResource(R.drawable.redbull);
        } else if ("Mercedes".equals(team)) {
            teamLogo.setImageResource(R.drawable.mercedes);
        } else if ("McLaren".equals(team)) {
            teamLogo.setImageResource(R.drawable.mclaren);
        }

        Button startButton = findViewById(R.id.startButton);

        startButton.setOnClickListener(v -> {
            Intent intent = new Intent(SuccessActivity.this, HomeActivity.class);

            intent.putExtra("name", name);
            intent.putExtra("country", country);
            intent.putExtra("team", team);

            startActivity(intent);
        });
    }
}