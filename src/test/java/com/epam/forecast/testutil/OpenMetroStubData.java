package com.epam.forecast.testutil;

import com.epam.forecast.domain.Daily;
import com.epam.forecast.domain.OpenMetroForecastClientResponse;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Test utility that constructs an OpenMetroForecastClientResponse matching the provided JSON.
 */
public class OpenMetroStubData {

    public static OpenMetroForecastClientResponse buildResponse() {
        OpenMetroForecastClientResponse resp = new OpenMetroForecastClientResponse();
        resp.timezone = "IST";
        resp.timezoneAbbreviation = "GMT+5:30";

        Daily daily = new Daily();
        DateTimeFormatter dateFmt = DateTimeFormatter.ISO_LOCAL_DATE;
        DateTimeFormatter dtFmt = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
        String currentDate = LocalDate.now().format(dateFmt);

        List<LocalDate> times = new ArrayList<>();
        List<LocalDateTime> sunrises = new ArrayList<>();
        List<LocalDateTime> sunsets = new ArrayList<>();

        String[] dates = {currentDate ,"2025-10-21","2025-10-22","2025-10-23","2025-10-24","2025-10-25","2025-10-26"};
        String[] sunriseStr = {currentDate+"T11:11","2025-10-21T11:13","2025-10-22T11:14","2025-10-23T11:16","2025-10-24T11:18","2025-10-25T11:20","2025-10-26T11:22"};
        String[] sunsetStr = {currentDate+"T21:30","2025-10-21T21:28","2025-10-22T21:26","2025-10-23T21:24","2025-10-24T21:22","2025-10-25T21:20","2025-10-26T21:18"};

        for (int i = 0; i < dates.length; i++) {
            times.add(LocalDate.parse(dates[i], dateFmt));
            sunrises.add(LocalDateTime.parse(sunriseStr[i], dtFmt));
            sunsets.add(LocalDateTime.parse(sunsetStr[i], dtFmt));
        }

        daily.time = times;
        daily.sunrise = sunrises;
        daily.sunset = sunsets;

        resp.daily = daily;
        return resp;
    }

    public static String rawJson() {
        return "{\"latitude\":52.5,\"longitude\":13.419998,\"generationtime_ms\":0.0073909759521484375,\"utc_offset_seconds\":19800,\"timezone\":\"IST\",\"timezone_abbreviation\":\"GMT+5:30\",\"elevation\":39.0,\"daily_units\":{\"time\":\"iso8601\",\"sunrise\":\"iso8601\",\"sunset\":\"iso8601\"},\"daily\":{\"time\":[\"2025-10-20\",\"2025-10-21\",\"2025-10-22\",\"2025-10-23\",\"2025-10-24\",\"2025-10-25\",\"2025-10-26\"],\"sunrise\":[\"2025-10-20T11:11\",\"2025-10-21T11:13\",\"2025-10-22T11:14\",\"2025-10-23T11:16\",\"2025-10-24T11:18\",\"2025-10-25T11:20\",\"2025-10-26T11:22\"],\"sunset\":[\"2025-10-20T21:30\",\"2025-10-21T21:28\",\"2025-10-22T21:26\",\"2025-10-23T21:24\",\"2025-10-24T21:22\",\"2025-10-25T21:20\",\"2025-10-26T21:18\"]}}";
    }
}
