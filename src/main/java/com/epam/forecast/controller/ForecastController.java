package com.epam.forecast.controller;

import com.epam.forecast.domain.ForecastApiResponse;
import com.epam.forecast.service.ForecastService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/api")
public class ForecastController {
    private final ForecastService forecastService;

    public ForecastController(ForecastService forecastService) {
        this.forecastService = forecastService;
    }

    @Operation(
            summary = "Get sunrise and sunset timing forecast",
            description = "Retrieves the sun rise and sun set forecast information for a specified city"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Successful operation"
    )
    @ApiResponse(responseCode = "400", description = "Invalid city supplied")
    @GetMapping("/sun-forecast")
    public ResponseEntity<ForecastApiResponse> getSunForecast(@RequestParam String city) {
        return ResponseEntity.ok(forecastService.getSunForecast(city));
    }
}
