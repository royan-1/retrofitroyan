package com.bmkg.retrofit.model;

public class CuacaItem {
    public String datetime;
    public int t;
    public double tp;
    public String weather_desc;
    public String weather_desc_en;
    public String image;
    public String local_datetime;
    public int humidity;
    public double wind_speed;

    public String getHour() {
        if (local_datetime != null && local_datetime.length() >= 16) {
            return local_datetime.substring(11, 16);
        }
        return "00:00";
    }

    public String getDayName() {
        if (local_datetime != null && local_datetime.length() >= 10) {
            String date = local_datetime.substring(8, 10);
            return date.startsWith("0") ? date.substring(1) : date;
        }
        return "";
    }
}