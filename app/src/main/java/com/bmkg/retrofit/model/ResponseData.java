package com.bmkg.retrofit.model;

import java.util.List;

public class ResponseData {
    public LokasiModel lokasi;
    public List<DataItem> data;

    public boolean hasData() {
        return data != null && !data.isEmpty();
    }
}