package com.epam.forecast.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Builder
@Data
@AllArgsConstructor
public class ForecastApiResponse {
    public String city;
    public String sunrise;
    public String sunset;

    @JsonProperty("enhanced_message")
    public String enhancedMessage;

    public static ForecastApiResponse from(String city, OpenMetroForecastClientResponse openMetroForecastClientResponse, int dateIndex, String enhancedMessage) {

        return ForecastApiResponse.builder()
                .city(city)
                .sunrise(openMetroForecastClientResponse.daily.sunrise.get(dateIndex).toString())
                .sunset(openMetroForecastClientResponse.daily.sunset.get(dateIndex).toString())
                .enhancedMessage(enhancedMessage)
                .build();

//        return new ForecastApiResponse(city, sunrise, sunset, enhancedMessage);
    }
}
