package com.epam.forecast.service;

import com.epam.forecast.config.OpenAIConfig;
import com.epam.forecast.domain.ForecastApiResponse;
import com.epam.forecast.domain.OpenMetroForecastClientResponse;
import com.epam.forecast.enums.City;
import com.epam.forecast.gateway.OpenMetroGateway;
import com.epam.forecast.prompts.PromptCollection;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.exception.HttpException;
import dev.langchain4j.model.chat.request.ChatRequest;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


@Service
public class ForecastService {

    private final OpenMetroGateway openMetroGateway;
    private final OpenAiChatModel openAiChatModel;

    public ForecastService(OpenMetroGateway openMetroGateway, OpenAiChatModel openAiChatModel) {

        this.openMetroGateway = openMetroGateway;
        this.openAiChatModel = openAiChatModel;
    }


    public ForecastApiResponse getSunForecast(String city) {
        String[] cityDetails = City.getCityDetails(city.toUpperCase());
        OpenMetroForecastClientResponse openMetroForecastClientResponse = openMetroGateway.getSunriseAndSunsetTimings(cityDetails);
        if (openMetroForecastClientResponse == null || openMetroForecastClientResponse.daily == null || openMetroForecastClientResponse.daily.sunrise == null || openMetroForecastClientResponse.daily.sunset == null) {
            throw new IllegalArgumentException("Invalid response from open metro client");
        }
        String aiResponse = getAIResponse(city, openMetroForecastClientResponse);
        return prepareResponse(openMetroForecastClientResponse, aiResponse, city);

    }

    private ForecastApiResponse prepareResponse(OpenMetroForecastClientResponse openMetroForecastClientResponse, String aiResponse, String city) {
        String currentDate = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE);
        int dateIndex = openMetroForecastClientResponse.daily.time.stream()
                .map(LocalDate::toString)
                .toList()
                .indexOf(currentDate);
        return ForecastApiResponse.from(city, openMetroForecastClientResponse, dateIndex, aiResponse);
    }

    private String getAIResponse(String city, OpenMetroForecastClientResponse openMetroForecastClientResponse) {
        String prompt = PromptCollection.get_sunrise_sunset_prompt(openMetroForecastClientResponse.toString(), city);
        UserMessage userMessage = new UserMessage(prompt);

        ChatRequest chatRequest = ChatRequest.builder()
                .messages(userMessage)
                .parameters(OpenAIConfig.getParameters())
                .build();
        try {
            return openAiChatModel.doChat(chatRequest).aiMessage().text();
        } catch (HttpException e) {
            throw new RuntimeException("Error while calling model", e);
        }
    }
}
