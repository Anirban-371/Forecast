package com.epam.forecast.gateway;

import com.epam.forecast.domain.Daily;
import com.epam.forecast.domain.OpenMetroForecastClientResponse;
import com.epam.forecast.testutil.OpenMetroStubData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

class OpenMetroGatewayTest {

    private RestClient restClient;
    private OpenMetroGateway gateway;

    @BeforeEach
    void setUp() {
        restClient = Mockito.mock(RestClient.class, Mockito.RETURNS_DEEP_STUBS);
        gateway = new OpenMetroGateway(restClient);
    }

    @Test
    void testGetSunriseAndSunsetTimingsReturnsResponseWhenRestClientSucceeds() {
        when(restClient.get().uri(anyString()).retrieve().body(OpenMetroForecastClientResponse.class)).thenReturn(OpenMetroStubData.buildResponse());

        OpenMetroForecastClientResponse actual = gateway.getSunriseAndSunsetTimings(new String[]{"12", "77"});

        assertNotNull(actual);
        assertNotNull(actual.daily);
        assertEquals(OpenMetroStubData.buildResponse().daily.time.size(), actual.daily.time.size());
    }

    @Test
    void testRecoverThrowsRuntimeExceptionWithCauseWhenRestClientException() {
        RestClientException cause = new RestClientException("downstream error");
        RuntimeException ex = assertThrows(RuntimeException.class, () -> gateway.recover(cause));
        assertTrue(ex.getMessage().contains("Failed to fetch weather data"));
        assertSame(cause, ex.getCause());
    }
}