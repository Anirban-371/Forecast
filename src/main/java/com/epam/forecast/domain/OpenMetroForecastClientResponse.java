package com.epam.forecast.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import org.springframework.web.bind.annotation.GetMapping;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
public class OpenMetroForecastClientResponse {
    public String timezone;

    @JsonProperty("timezone_abbreviation")
    public String timezoneAbbreviation;

    public Daily daily;
}
