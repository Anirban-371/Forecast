package com.epam.forecast.service;

import com.epam.forecast.enums.AIModels;
import com.epam.forecast.gateway.OpenMetroGateway;
import com.epam.forecast.testutil.OpenMetroStubData;
import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.exception.HttpException;
import dev.langchain4j.model.chat.request.ChatRequest;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
@ExtendWith(MockitoExtension.class)
class ForecastServiceTest {

    @Mock
    private OpenMetroGateway openMetroGateway;
    @Mock
    private OpenAiChatModel openAiChatModel;
    private ForecastService service;
    private AIModels aiModels;
    private AiMessage aiMessage;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(com.epam.forecast.config.OpenAIConfig.class, "modelName", "GPT35TURBO");
        service = new ForecastService(openMetroGateway, openAiChatModel);
        aiMessage = mock(AiMessage.class);
    }

    @Test
    void testGetForecastShouldSucceed() {
        when(openMetroGateway.getSunriseAndSunsetTimings(any(String[].class))).thenReturn(OpenMetroStubData.buildResponse());

        when(aiMessage.text()).thenReturn("Friendly message");
        ChatResponse  chatResponse = ChatResponse.builder().aiMessage(aiMessage).build();
        when(openAiChatModel.doChat(any(ChatRequest.class))).thenReturn(chatResponse);
        var response = service.getSunForecast("PARIS");

        assertNotNull(response);
        assertEquals("PARIS", response.city);
        assertTrue(response.enhancedMessage.contains("Friendly message"));
    }

    @Test
    void testAIResponseSucceeds() {
        when(openMetroGateway.getSunriseAndSunsetTimings(any(String[].class))).thenReturn(OpenMetroStubData.buildResponse());
        when(aiMessage.text()).thenReturn("In Paris, the sun will rise tomorrow at 7:12 AM IST and set at 5:49 PM IST — a\n" +
                "perfect time to enjoy the golden hour!");
        ChatResponse  chatResponse = ChatResponse.builder().aiMessage(aiMessage).build();
        when(openAiChatModel.doChat(any(ChatRequest.class))).thenReturn(chatResponse);
        var response = service.getSunForecast("PARIS");

        assertNotNull(response);
        String enhanced = response.enhancedMessage;
        assertNotNull(enhanced);
        assertTrue(enhanced.length() >= 20);
        assertTrue(enhanced.toLowerCase().contains("sun") || enhanced.toLowerCase().contains("sunrise") || enhanced.toLowerCase().contains("sunset"));
        assertTrue(enhanced.toUpperCase().contains("PARIS"));
    }

    @Test
    void testGetForecastThrowsIllegalArgumentWhenGatewayReturnsInvalid() {
        when(openMetroGateway.getSunriseAndSunsetTimings(any(String[].class))).thenReturn(null);
        assertThrows(IllegalArgumentException.class, () -> service.getSunForecast("PARIS"));
    }

    @Test
    void testGetForecastThrowsRuntimeOnHttpException() {
        when(openMetroGateway.getSunriseAndSunsetTimings(any(String[].class))).thenReturn(OpenMetroStubData.buildResponse());
        when(openAiChatModel.doChat(any(ChatRequest.class))).thenThrow(new HttpException(HttpStatus.INTERNAL_SERVER_ERROR.value(),"OpenAI error"));
        assertThrows(RuntimeException.class, () -> service.getSunForecast("PARIS"));
    }
}