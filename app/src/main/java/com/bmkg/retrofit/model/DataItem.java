package com.bmkg.retrofit.model;

import java.util.List;

public class DataItem {
    public LokasiModel lokasi;
    public List<List<CuacaItem>> cuaca;

    public int getTodayMaxTemp() {
        if (cuaca == null || cuaca.isEmpty() || cuaca.get(0).isEmpty()) return 0;
        int maxTemp = Integer.MIN_VALUE;
        for (CuacaItem item : cuaca.get(0)) {
            if (item.t > maxTemp) maxTemp = item.t;
        }
        return maxTemp;
    }

    public int getTodayMinTemp() {
        if (cuaca == null || cuaca.isEmpty() || cuaca.get(0).isEmpty()) return 0;
        int minTemp = Integer.MAX_VALUE;
        for (CuacaItem item : cuaca.get(0)) {
            if (item.t < minTemp) minTemp = item.t;
        }
        return minTemp;
    }
}