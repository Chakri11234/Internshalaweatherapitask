package com.WeatherApiIntegration.Internshala_Task.Controller;

import com.WeatherApiIntegration.Internshala_Task.Components.CityRequest;
import com.WeatherApiIntegration.Internshala_Task.Components.WeatherResponce;
import com.WeatherApiIntegration.Internshala_Task.Service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;

@RestController
@RequestMapping("/weather")
public class WeatherApiController {

    @Autowired
    private WeatherService weatherService;


    //this is for get method we use the link to pass the city
    @GetMapping("/{city}")
    public ResponseEntity<?> getCityWeather(@PathVariable String city) {

        try {
            WeatherResponce response = weatherService.getWeather(city);

            // If your service returns null or empty
            if (response == null) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body("Invalid city or API returned no data");
            }

            // Success
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(response);

        } catch (HttpClientErrorException e) {

            // If API returns 404 not found
            if (e.getStatusCode() == HttpStatus.NOT_FOUND) {
                return ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .body("City not found: " + city);
            }

            // Other client-side errors
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Bad request: " + e.getMessage());

        } catch (ResourceAccessException e) {
            // Network issues
            return ResponseEntity
                    .status(HttpStatus.GATEWAY_TIMEOUT)
                    .body("Weather API not reachable or timed out");

        } catch (Exception e) {
            // Unknown error
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Something went wrong: " + e.getMessage());
        }
    }



    //this is for post method we use the json to pass the city
    @PostMapping("/city")
    public ResponseEntity<?> getCityWeatherr(@RequestBody CityRequest city) {

        try {
            WeatherResponce response = weatherService.getWeatherr(city.getCity());

            // If your service returns null or empty
            if (response == null) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body("Invalid city or API returned no data");
            }

            // Success
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(response);

        } catch (HttpClientErrorException e) {

            // If API returns 404 not found
            if (e.getStatusCode() == HttpStatus.NOT_FOUND) {
                return ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .body("City not found: " + city);
            }

            // Other client-side errors
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Bad request: " + e.getMessage());

        } catch (ResourceAccessException e) {
            // Network issues
            return ResponseEntity
                    .status(HttpStatus.GATEWAY_TIMEOUT)
                    .body("Weather API not reachable or timed out");

        } catch (Exception e) {
            // Unknown error
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Something went wrong: " + e.getMessage());
        }
    }

}
