package com.epam.forecast.controller;

import com.epam.forecast.domain.ForecastApiResponse;
import com.epam.forecast.domain.OpenMetroForecastClientResponse;
import com.epam.forecast.exception.GlobalExceptionHandler;
import com.epam.forecast.service.ForecastService;
import com.epam.forecast.testutil.OpenMetroStubData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.anyString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ForecastControllerTest {

	private ForecastService forecastService;
	private MockMvc mockMvc;

	@BeforeEach
	void setUp() {
		forecastService = Mockito.mock(ForecastService.class);
		ForecastController controller = new ForecastController(forecastService);
		mockMvc = MockMvcBuilders.standaloneSetup(controller)
				.setControllerAdvice(new GlobalExceptionHandler())
				.build();
	}

	@Test
	void testGetForecastReturns200() throws Exception {
        OpenMetroForecastClientResponse openMetroForecastClientResponse= OpenMetroStubData.buildResponse();
		ForecastApiResponse apiResponse = ForecastApiResponse.from("Paris", openMetroForecastClientResponse, 0, "Enhanced message");
		Mockito.when(forecastService.getSunForecast(anyString())).thenReturn(apiResponse);

		mockMvc.perform(get("/v1/api/sun-forecast").param("city", "Paris").accept(MediaType.APPLICATION_JSON))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.city").value("Paris"))
				.andExpect(jsonPath("$.sunrise").isNotEmpty())
				.andExpect(jsonPath("$.sunset").isNotEmpty())
				.andExpect(jsonPath("$.enhanced_message").value("Enhanced message"));
	}

	@Test
	void testGetForecastReturns400WhenThrowsIllegalArgument() throws Exception {
		Mockito.when(forecastService.getSunForecast(anyString())).thenThrow(new IllegalArgumentException("Invalid city supplied"));

		mockMvc.perform(get("/v1/api/sun-forecast").param("city", "Unknown").accept(MediaType.APPLICATION_JSON))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.detail").value("Invalid city supplied"));
	}

	@Test
	void testGetForecastReturns400WhenCityParameterIsMissing() throws Exception {
		mockMvc.perform(get("/v1/api/sun-forecast").accept(MediaType.APPLICATION_JSON))
				.andExpect(status().isBadRequest());
	}
}