package com.WeatherApiIntegration.Internshala_Task.Service;

import com.WeatherApiIntegration.Internshala_Task.Components.WeatherApiResponse;
import com.WeatherApiIntegration.Internshala_Task.Components.WeatherResponce;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class WeatherService {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${weather.api.key}")
    private String apiKey;

    private final String BASE_URL = "https://api.openweathermap.org/data/2.5/weather";

    public WeatherResponce getWeather(String city) {

        String url = BASE_URL + "?q=" + city + "&appid=" + apiKey + "&units=metric";

        ResponseEntity<WeatherApiResponse> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                HttpEntity.EMPTY,
                WeatherApiResponse.class
        );

        WeatherApiResponse raw = response.getBody();
        WeatherResponce cleaned = new WeatherResponce();

        cleaned.setTemperature(raw.getMain().getTemp());
        cleaned.setCity(raw.getName());
        cleaned.setDescription(raw.getWeather().getFirst().getDescription());
        cleaned.setHumidity(raw.getMain().getHumidity());
        cleaned.setWindSpeed(raw.getWind().getSpeed());

        return cleaned;
    }

    public WeatherResponce getWeatherr(String city) {

        String url = BASE_URL + "?q=" + city + "&appid=" + apiKey + "&units=metric";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + apiKey);


        Map<String, Object> body = new HashMap<>();
        body.put("city", city);


        HttpEntity<Map<String, Object>> requestEntity = new HttpEntity<>(body, headers);

        ResponseEntity<WeatherApiResponse> response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                requestEntity,
                WeatherApiResponse.class
        );
        WeatherApiResponse raw = response.getBody();
        WeatherResponce cleaned = new WeatherResponce();

        cleaned.setTemperature(raw.getMain().getTemp());
        cleaned.setCity(raw.getName());
        cleaned.setDescription(raw.getWeather().getFirst().getDescription());
        cleaned.setHumidity(raw.getMain().getHumidity());
        cleaned.setWindSpeed(raw.getWind().getSpeed());

        return cleaned;
    }
}
