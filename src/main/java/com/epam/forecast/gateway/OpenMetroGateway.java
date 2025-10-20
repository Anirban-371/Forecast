package com.epam.forecast.gateway;

import com.epam.forecast.domain.OpenMetroForecastClientResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Component
//@RequiredArgsConstructor
public class OpenMetroGateway {
    public static final String baseUrl = "https://api.open-meteo.com/v1";

    private final RestClient restClient;

    public OpenMetroGateway(RestClient restClient){
        this.restClient = restClient;
    }
    @Retryable(
            retryFor = {RestClientException.class},
            maxAttempts = 3,
            backoff = @Backoff(delay = 1000, multiplier = 2)
    )
    public OpenMetroForecastClientResponse getSunriseAndSunsetTimings(String[] cityDetails) {
        return restClient.get().uri(baseUrl + String.format("/forecast?latitude=%s&longitude=%s&daily=sunrise,sunset&timezone=IST",
                cityDetails[0], cityDetails[1])).retrieve().body(OpenMetroForecastClientResponse.class);
    }
    @Recover
    public OpenMetroForecastClientResponse recover(RestClientException e) {
        throw new RuntimeException("Failed to fetch weather data after retries: " + e.getMessage(), e);
    }

}
