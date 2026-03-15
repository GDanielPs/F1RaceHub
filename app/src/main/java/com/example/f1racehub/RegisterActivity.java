package com.example.f1racehub;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.RadioButton;
import android.widget.AutoCompleteTextView;
import android.widget.ArrayAdapter;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText nameInput;
    AutoCompleteTextView countryInput;
    Button registerButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        nameInput = findViewById(R.id.nameInput);
        countryInput = findViewById(R.id.countryInput);

        String[] countries = {
                "🇨🇴 Colombia",
                "🇲🇽 México",
                "🇪🇸 España",
                "🇦🇷 Argentina",
                "🇧🇷 Brasil",
                "🇺🇸 Estados Unidos"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                countries
        );

        countryInput.setAdapter(adapter);

        registerButton = findViewById(R.id.registerButton);

        RadioButton ferrari = findViewById(R.id.teamFerrari);
        RadioButton redbull = findViewById(R.id.teamRedBull);
        RadioButton mercedes = findViewById(R.id.teamMercedes);
        RadioButton mclaren = findViewById(R.id.teamMcLaren);

        android.view.View.OnClickListener teamListener = v -> {

            ferrari.setChecked(false);
            redbull.setChecked(false);
            mercedes.setChecked(false);
            mclaren.setChecked(false);

            // reset scale of all cards
            ferrari.animate().scaleX(1f).scaleY(1f).setDuration(150);
            redbull.animate().scaleX(1f).scaleY(1f).setDuration(150);
            mercedes.animate().scaleX(1f).scaleY(1f).setDuration(150);
            mclaren.animate().scaleX(1f).scaleY(1f).setDuration(150);

            RadioButton selected = (RadioButton) v;
            selected.setChecked(true);

            // small grow animation (LED highlight feel)
            selected.animate()
                    .scaleX(1.08f)
                    .scaleY(1.08f)
                    .setDuration(150);
        };

        ferrari.setOnClickListener(teamListener);
        redbull.setOnClickListener(teamListener);
        mercedes.setOnClickListener(teamListener);
        mclaren.setOnClickListener(teamListener);

        registerButton.setOnClickListener(v -> {

            String name = nameInput.getText().toString();
            String country = countryInput.getText().toString();

            Intent intent = new Intent(RegisterActivity.this, SuccessActivity.class);

            intent.putExtra("name", name);
            intent.putExtra("country", country);

            RadioButton ferrariBtn = findViewById(R.id.teamFerrari);
            RadioButton redbullBtn = findViewById(R.id.teamRedBull);
            RadioButton mercedesBtn = findViewById(R.id.teamMercedes);
            RadioButton mclarenBtn = findViewById(R.id.teamMcLaren);

            String team = "";

            if (ferrariBtn.isChecked()) {
                team = ferrariBtn.getText().toString();
            } else if (redbullBtn.isChecked()) {
                team = redbullBtn.getText().toString();
            } else if (mercedesBtn.isChecked()) {
                team = mercedesBtn.getText().toString();
            } else if (mclarenBtn.isChecked()) {
                team = mclarenBtn.getText().toString();
            }

            intent.putExtra("team", team);

            startActivity(intent);

        });
    }
}