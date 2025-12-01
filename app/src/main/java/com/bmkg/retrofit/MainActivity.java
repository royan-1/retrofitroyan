package com.bmkg.retrofit;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.TextView;

import com.bmkg.retrofit.adapter.LocationAdapter;
import com.bmkg.retrofit.model.Location;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvLocations;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tvTitle = findViewById(R.id.tvTitle);
        tvTitle.setText("Pilih Kelurahan");

        rvLocations = findViewById(R.id.rvLocations);
        rvLocations.setLayoutManager(new LinearLayoutManager(this));

        List<Location> locations = getSragiVillages();

        LocationAdapter adapter = new LocationAdapter(locations, location -> {
            Intent intent = new Intent(MainActivity.this, WeatherActivity.class);
            intent.putExtra("location_code", location.getCode());
            intent.putExtra("location_name", location.getFullName());
            startActivity(intent);
        });

        rvLocations.setAdapter(adapter);
    }

    private List<Location> getSragiVillages() {
        List<Location> villages = new ArrayList<>();

        villages.add(new Location("1", "Sragi", "33.26.10.2001",
                "Jawa Tengah", "Kabupaten Pekalongan", "Sragi"));
        villages.add(new Location("2", "Sumub Kidul", "33.26.10.2002",
                "Jawa Tengah", "Kabupaten Pekalongan", "Sragi"));
        villages.add(new Location("3", "Sumub Lor", "33.26.10.2003",
                "Jawa Tengah", "Kabupaten Pekalongan", "Sragi"));
        villages.add(new Location("4", "Kertijayan", "33.26.10.2004",
                "Jawa Tengah", "Kabupaten Pekalongan", "Sragi"));
        villages.add(new Location("5", "Bulakpelem", "33.26.10.2005",
                "Jawa Tengah", "Kabupaten Pekalongan", "Sragi"));
        villages.add(new Location("6", "Bulaksari", "33.26.10.2006",
                "Jawa Tengah", "Kabupaten Pekalongan", "Sragi"));
        villages.add(new Location("7", "Sijambe", "33.26.10.2007",
                "Jawa Tengah", "Kabupaten Pekalongan", "Sragi"));
        villages.add(new Location("8", "Sijambe Kidul", "33.26.10.2008",
                "Jawa Tengah", "Kabupaten Pekalongan", "Sragi"));
        villages.add(new Location("9", "Tegalontar", "33.26.10.2009",
                "Jawa Tengah", "Kabupaten Pekalongan", "Sragi"));
        villages.add(new Location("10", "Sragi Lor", "33.26.10.2010",
                "Jawa Tengah", "Kabupaten Pekalongan", "Sragi"));

        return villages;
    }
}