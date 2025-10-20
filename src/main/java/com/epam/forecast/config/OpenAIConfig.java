package com.epam.forecast.config;

import com.epam.forecast.enums.AIModels;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.openai.OpenAiChatRequestParameters;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Value;

@Configuration
public class OpenAIConfig {

    private static String modelName;

    @Value("${openai.chat-model.model-name}")
    public void setModelName(String modelName) {
        OpenAIConfig.modelName = modelName;
    }

    @Bean
    public OpenAiChatModel openAiChatModel(@Value("${openai.chat-model.api-key}") String openApiKey) {
        return OpenAiChatModel.builder()
                .apiKey(openApiKey)
                .build();
    }

    public static OpenAiChatRequestParameters getParameters() {
        return OpenAiChatRequestParameters.builder()
                .temperature(0.7)
                .modelName(AIModels.getModel(modelName))
                .topP(1.0)
                .presencePenalty(0.0)
                .frequencyPenalty(0.0)
                .build();
    }
}
