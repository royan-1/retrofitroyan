package com.bmkg.retrofit.model;

public class DailyForecast {
    private String dateLabel;
    private String dayName;
    private int maxTemp;
    private int minTemp;
    private String description;
    private String iconUrl;
    private int rainChance;
    private int humidity;

    public DailyForecast(String dateLabel, String dayName, int maxTemp, int minTemp,
                         String description, String iconUrl, int rainChance, int humidity) {
        this.dateLabel = dateLabel;
        this.dayName = dayName;
        this.maxTemp = maxTemp;
        this.minTemp = minTemp;
        this.description = description;
        this.iconUrl = iconUrl;
        this.rainChance = rainChance;
        this.humidity = humidity;
    }

    public String getDateLabel() { return dateLabel; }
    public String getDayName() { return dayName; }
    public int getMaxTemp() { return maxTemp; }
    public int getMinTemp() { return minTemp; }
    public String getDescription() { return description; }
    public String getIconUrl() { return iconUrl; }
    public int getRainChance() { return rainChance; }
    public int getHumidity() { return humidity; }
}