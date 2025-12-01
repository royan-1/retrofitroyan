package com.bmkg.retrofit;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bmkg.retrofit.adapter.DailyForecastAdapter;
import com.bmkg.retrofit.adapter.WeatherHourAdapter;
import com.bmkg.retrofit.api.ApiClient;
import com.bmkg.retrofit.api.ApiService;
import com.bmkg.retrofit.model.CuacaItem;
import com.bmkg.retrofit.model.DailyForecast;
import com.bmkg.retrofit.model.DataItem;
import com.bmkg.retrofit.model.ResponseData;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class WeatherActivity extends AppCompatActivity {

    private TextView tvLocation, tvCurrentTemp, tvWeatherDesc, tvTempRange, tvUpdateTime;
    private RecyclerView rvHourly, rvDaily;
    private String locationCode, locationName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weather);

        locationCode = getIntent().getStringExtra("location_code");
        locationName = getIntent().getStringExtra("location_name");

        initViews();
        loadWeatherData();
    }

    private void initViews() {
        tvLocation = findViewById(R.id.tvLocation);
        tvCurrentTemp = findViewById(R.id.tvCurrentTemp);
        tvWeatherDesc = findViewById(R.id.tvWeatherDesc);
        tvTempRange = findViewById(R.id.tvTempRange);
        tvUpdateTime = findViewById(R.id.tvUpdateTime);

        tvLocation.setText(locationName != null ? locationName : "Sragi, Pekalongan");

        // Setup hourly forecast RecyclerView
        rvHourly = findViewById(R.id.rvHourly);
        rvHourly.setLayoutManager(new LinearLayoutManager(this,
                LinearLayoutManager.HORIZONTAL, false));

        // Setup daily forecast RecyclerView
        rvDaily = findViewById(R.id.rvDaily);
        rvDaily.setLayoutManager(new LinearLayoutManager(this,
                LinearLayoutManager.HORIZONTAL, false));
    }

    private void loadWeatherData() {
        ApiService apiService = ApiClient.getBmkgClient().create(ApiService.class);
        Call<ResponseData> call = apiService.getWeatherByAdm4(locationCode);

        call.enqueue(new Callback<ResponseData>() {
            @Override
            public void onResponse(Call<ResponseData> call, Response<ResponseData> response) {
                if (response.isSuccessful() && response.body() != null) {
                    ResponseData responseData = response.body();
                    updateUI(responseData);
                } else {
                    tvWeatherDesc.setText(getString(R.string.failed_load));
                }
            }

            @Override
            public void onFailure(Call<ResponseData> call, Throwable t) {
                tvWeatherDesc.setText(getString(R.string.failed_load));
            }
        });
    }

    private void updateUI(ResponseData responseData) {
        if (!responseData.hasData()) return;

        DataItem dataItem = responseData.data.get(0);

        // Update current weather
        if (!dataItem.cuaca.isEmpty() && !dataItem.cuaca.get(0).isEmpty()) {
            CuacaItem currentWeather = dataItem.cuaca.get(0).get(0);
            tvCurrentTemp.setText(currentWeather.t + "°");
            tvWeatherDesc.setText(currentWeather.weather_desc);
        }

        // Update temperature range
        tvTempRange.setText(dataItem.getTodayMaxTemp() + "° / " +
                dataItem.getTodayMinTemp() + "°");

        // Update time
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm", Locale.getDefault());
        tvUpdateTime.setText(getString(R.string.updated) + sdf.format(new Date()));

        // Setup hourly forecast
        List<CuacaItem> hourlyForecast = new ArrayList<>();
        if (!dataItem.cuaca.isEmpty() && !dataItem.cuaca.get(0).isEmpty()) {
            for (int i = 0; i < Math.min(6, dataItem.cuaca.get(0).size()); i++) {
                hourlyForecast.add(dataItem.cuaca.get(0).get(i));
            }
        }
        rvHourly.setAdapter(new WeatherHourAdapter(hourlyForecast, this));

        // Setup daily forecast
        List<DailyForecast> dailyForecasts = new ArrayList<>();
        String[] days = {"Ming", "Sen", "Sel", "Rab", "Kam", "Jum", "Sab"};

        for (int i = 0; i < Math.min(5, dataItem.cuaca.size()); i++) {
            List<CuacaItem> dayData = dataItem.cuaca.get(i);
            if (dayData.isEmpty()) continue;

            int maxTemp = Integer.MIN_VALUE;
            int minTemp = Integer.MAX_VALUE;
            int totalHumidity = 0;
            double totalTp = 0;

            for (CuacaItem item : dayData) {
                if (item.t > maxTemp) maxTemp = item.t;
                if (item.t < minTemp) minTemp = item.t;
                totalHumidity += item.humidity;
                totalTp += item.tp;
            }

            CuacaItem representative = dayData.get(dayData.size() / 2);
            int avgHumidity = dayData.size() > 0 ? totalHumidity / dayData.size() : 0;
            int rainChance = (int) Math.min(100, Math.round(totalTp * 10));

            try {
                SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM", Locale.getDefault());
                Date date = new Date();
                date.setTime(date.getTime() + (i * 24 * 60 * 60 * 1000L));
                String dayName = days[date.getDay()];
                String dateLabel = dateFormat.format(date);

                dailyForecasts.add(new DailyForecast(
                        dateLabel, dayName, maxTemp, minTemp,
                        representative.weather_desc, representative.image,
                        rainChance, avgHumidity
                ));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        rvDaily.setAdapter(new DailyForecastAdapter(dailyForecasts, this));
    }
}