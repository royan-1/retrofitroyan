package com.bmkg.retrofit.model;

public class Location {
    private String id;
    private String name;
    private String code;
    private String province;
    private String regency;
    private String district;

    public Location(String id, String name, String code, String province, String regency, String district) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.province = province;
        this.regency = regency;
        this.district = district;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getCode() { return code; }
    public String getProvince() { return province; }
    public String getRegency() { return regency; }
    public String getDistrict() { return district; }

    public String getFullName() {
        return name + ", " + district + ", " + regency;
    }
}