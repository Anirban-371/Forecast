package com.epam.forecast.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Daily {

    public List<LocalDate> time;
    public List<LocalDateTime> sunrise;
    public List<LocalDateTime> sunset;
}