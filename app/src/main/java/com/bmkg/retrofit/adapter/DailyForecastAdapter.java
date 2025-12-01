package com.bmkg.retrofit.adapter;

import android.content.Context;
import android.graphics.drawable.PictureDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bmkg.retrofit.R;
import com.bmkg.retrofit.model.DailyForecast;
import com.bmkg.retrofit.utils.SvgSoftwareLayerSetter;
import com.bumptech.glide.Glide;
import java.util.List;

public class DailyForecastAdapter extends RecyclerView.Adapter<DailyForecastAdapter.ViewHolder> {

    private final List<DailyForecast> forecasts;
    private final Context context;

    public DailyForecastAdapter(List<DailyForecast> forecasts, Context context) {
        this.forecasts = forecasts;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_daily_forecast, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        DailyForecast forecast = forecasts.get(position);

        holder.tvDay.setText(forecast.getDayName());
        holder.tvDate.setText(forecast.getDateLabel());
        holder.tvTemp.setText(forecast.getMaxTemp() + "°");
        holder.tvMinTemp.setText(forecast.getMinTemp() + "°");
        holder.tvDesc.setText(forecast.getDescription());
        holder.tvRain.setText(forecast.getRainChance() + "%");

        String iconUrl = forecast.getIconUrl().replace(" ", "%20");
        Glide.with(context)
                .as(PictureDrawable.class)
                .load(iconUrl)
                .into(new SvgSoftwareLayerSetter(holder.ivIcon));
    }

    @Override
    public int getItemCount() {
        return forecasts.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvDay, tvDate, tvTemp, tvMinTemp, tvDesc, tvRain;
        ImageView ivIcon;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDay = itemView.findViewById(R.id.tvDay);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvTemp = itemView.findViewById(R.id.tvTemp);
            tvMinTemp = itemView.findViewById(R.id.tvMinTemp);
            tvDesc = itemView.findViewById(R.id.tvDesc);
            tvRain = itemView.findViewById(R.id.tvRain);
            ivIcon = itemView.findViewById(R.id.ivIcon);
        }
    }
}