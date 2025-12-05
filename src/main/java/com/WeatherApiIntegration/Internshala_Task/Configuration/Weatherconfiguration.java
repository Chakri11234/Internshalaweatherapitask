package com.WeatherApiIntegration.Internshala_Task.Configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class Weatherconfiguration {
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
