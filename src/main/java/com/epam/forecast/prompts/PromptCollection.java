package com.epam.forecast.prompts;

import java.time.Instant;
import java.util.Date;

public class PromptCollection {

    public static final String WEATHER_AGENT_PROMPT= "You are a cheerful weather guide.";

    public static String get_sunrise_sunset_prompt(String data, String city){
        return String.format("""
                %s
            
                I will provide you with sunrise and sunset data for multiple days in a JSON-like string format.
                Use this data to find the sunrise and sunset times for today. The timestamp for today is %s.
            
                Then, craft a warm, conversational one-line message that feels natural and friendly — not robotic.
                It should sound like something you’d say in a daily weather update.
            
                The message should mention the city name and today’s sunrise and sunset times in 12-hour format with “AM/PM IST”.
            
                Example tone:
                ☀️ "In Paris, the sun will rise at 6:12 AM IST and set around 5:49 PM IST — a beautiful day to enjoy the golden glow!"
            
                Now, here’s the data:
                %s
            
                The city is: %s
            
                Respond only with the final friendly sentence, nothing else.
                """, WEATHER_AGENT_PROMPT, Date.from(Instant.now()), data, city);
    }
}
