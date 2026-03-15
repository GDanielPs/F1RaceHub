package com.example.f1racehub;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import android.os.CountDownTimer;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        ImageView teamLogo = findViewById(R.id.teamLogo);
        TextView nameText = findViewById(R.id.nameText);
        TextView countryText = findViewById(R.id.countryText);
        RecyclerView driversRecycler = findViewById(R.id.driversRecycler);
        List<Driver> driverList = new ArrayList<>();
        TextView countdownText = findViewById(R.id.countdownText);
        ImageView circuitImage = findViewById(R.id.circuitImage);
        Button exitButton = findViewById(R.id.exitButton);

        String name = getIntent().getStringExtra("name");
        String country = getIntent().getStringExtra("country");
        String team = getIntent().getStringExtra("team");

        nameText.setText(name);
        countryText.setText(country);

        if ("Ferrari".equals(team)) {
            teamLogo.setImageResource(R.drawable.ferrari);
        } else if ("Red Bull".equals(team)) {
            teamLogo.setImageResource(R.drawable.redbull);
        } else if ("Mercedes".equals(team)) {
            teamLogo.setImageResource(R.drawable.mercedes);
        } else if ("McLaren".equals(team)) {
            teamLogo.setImageResource(R.drawable.mclaren);
        }

        String url = "https://api.jolpi.ca/ergast/f1/current/driverStandings.json";

        RequestQueue queue = Volley.newRequestQueue(this);

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                response -> {

                    try {

                        JSONObject mrData = response.optJSONObject("MRData");

                        if (mrData != null) {

                            JSONObject standingsTable = mrData.optJSONObject("StandingsTable");
                            JSONArray standingsLists = standingsTable != null ? standingsTable.optJSONArray("StandingsLists") : null;

                            if (standingsLists != null && standingsLists.length() > 0) {

                                JSONArray drivers = standingsLists
                                        .optJSONObject(0)
                                        .optJSONArray("DriverStandings");

                                if (drivers != null) {
                                    for (int i = 0; i < Math.min(drivers.length(), 10); i++) {
                                        JSONObject driver = drivers.optJSONObject(i);
                                        String position = driver.optString("position");
                                        JSONObject info = driver.optJSONObject("Driver");
                                        String nameDriver = info != null ? info.optString("familyName") : "";
                                        String points = driver.optString("points");
                                        JSONObject constructor = driver.optJSONArray("Constructors").optJSONObject(0);
                                        String teamId = constructor != null ? constructor.optString("constructorId") : "";

                                        int logo = R.drawable.ferrari;

                                        switch (teamId) {
                                            case "red_bull":
                                                logo = R.drawable.redbull;
                                                break;

                                            case "ferrari":
                                                logo = R.drawable.ferrari;
                                                break;

                                            case "mercedes":
                                                logo = R.drawable.mercedes;
                                                break;

                                            case "mclaren":
                                                logo = R.drawable.mclaren;
                                                break;

                                            case "aston_martin":
                                                logo = R.drawable.astonmartin;
                                                break;

                                            case "alpine":
                                                logo = R.drawable.alpine;
                                                break;

                                            case "williams":
                                                logo = R.drawable.williams;
                                                break;

                                            case "haas":
                                                logo = R.drawable.haas;
                                                break;

                                            case "sauber":
                                                logo = R.drawable.sauber;
                                                break;

                                            case "rb":
                                                logo = R.drawable.rb;
                                                break;

                                            case "audi":
                                                logo = R.drawable.audi;
                                                break;
                                        }

                                        driverList.add(new Driver(position, nameDriver, points, logo));
                                    }
                                }

                                DriverAdapter adapter = new DriverAdapter(driverList);
                                driversRecycler.setLayoutManager(new LinearLayoutManager(this));
                                driversRecycler.setAdapter(adapter);

                            } else {
                                driversRecycler.setAdapter(new DriverAdapter(driverList));
                            }

                        } else {
                            // API returned unexpected structure
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        // Error reading API data
                    }

                },
                error -> { }
        );

        queue.add(request);

        String nextRaceUrl = "https://api.jolpi.ca/ergast/f1/current/next.json";

        JsonObjectRequest nextRaceRequest = new JsonObjectRequest(
                Request.Method.GET,
                nextRaceUrl,
                null,
                response -> {

                    try {

                        JSONObject raceTable = response
                                .getJSONObject("MRData")
                                .getJSONObject("RaceTable");

                        JSONArray races = raceTable.getJSONArray("Races");

                        if (races.length() > 0) {

                            JSONObject race = races.getJSONObject(0);

                            String raceName = race.getString("raceName");
                            String circuitId = race.getJSONObject("Circuit").getString("circuitId");
                            String date = race.getString("date");
                            String time = race.optString("time", "00:00:00Z");

                            String dateTime = date + "T" + time;

                            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
                            format.setTimeZone(TimeZone.getTimeZone("UTC"));

                            Date raceDate = format.parse(dateTime);

                            long raceTime = raceDate.getTime();
                            long now = System.currentTimeMillis();

                            long diff = raceTime - now;

                            switch (circuitId) {
                                case "shanghai":
                                    circuitImage.setImageResource(R.drawable.shanghai);
                                    break;
                                case "suzuka":
                                    circuitImage.setImageResource(R.drawable.suzuka);
                                    break;
                                case "monza":
                                    circuitImage.setImageResource(R.drawable.monza);
                                    break;
                                case "silverstone":
                                    circuitImage.setImageResource(R.drawable.silverstone);
                                    break;
                                case "spa":
                                    circuitImage.setImageResource(R.drawable.spa);
                                    break;
                                case "bahrain":
                                    circuitImage.setImageResource(R.drawable.bahrain);
                                    break;
                            }

                            if (diff > 0) {

                                new CountDownTimer(diff, 1000) {

                                    public void onTick(long millisUntilFinished) {

                                        long seconds = millisUntilFinished / 1000;
                                        long days = seconds / (24 * 3600);
                                        seconds %= (24 * 3600);
                                        long hours = seconds / 3600;
                                        seconds %= 3600;
                                        long minutes = seconds / 60;
                                        seconds %= 60;

                                        countdownText.setText(
                                                raceName + "\n" +
                                                date + "\n\n" +
                                                days + " días " +
                                                hours + " h " +
                                                minutes + " min " +
                                                seconds + " seg"
                                        );
                                    }

                                    public void onFinish() {
                                        countdownText.setText("¡La carrera está comenzando!");
                                    }

                                }.start();

                            } else {
                                countdownText.setText("La carrera ya comenzó");
                            }

                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        countdownText.setText("Error cargando próxima carrera");
                    }

                },
                error -> countdownText.setText("Error cargando próxima carrera")


        );

        queue.add(nextRaceRequest);

        exitButton.setOnClickListener(v -> {
            finishAffinity();
        });

    }
}