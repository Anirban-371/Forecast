package com.epam.forecast.enums;

public enum AIModels {
    GPT35TURBO("gpt-3.5-turbo");

    public String model;
    AIModels(String model){
        this.model= model;
    }

    public static String getModel(String modelName) {
        return AIModels.valueOf(modelName).model;
    }
}
