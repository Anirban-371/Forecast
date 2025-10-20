package com.epam.forecast.enums;

public enum City {
    PARIS ("52.5", "13.41");

    final String latitude;
    final String longitude;
    City(String latitude, String longitude){
        this.latitude= latitude;
        this.longitude = longitude;
    }

    public static String[] getCityDetails(String cityName) {
        try {
            City city = City.valueOf(cityName);
            return new String[]{city.latitude, city.longitude};
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("City Details is currently not available.");
        }
    }
}
