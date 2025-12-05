Project Overview
>     > This project is a Spring Boot application that integrates with the OpenWeatherMap API to fetch real-time weather data for cities. The application demonstrates:
>     > REST API integration
>     > JSON response handling
>     > Custom DTOs and error handling
>     > Returning structured weather data to clients

Features
>     Fetch current weather for any city
>     Show temperature, humidity, weather description, and wind speed
>     Supports both GET and POST requests
>     Handles errors like:
>     City not found
>     Network failures
>     Invalid API responses

API Endpoints
>     Method	Endpoint	Description
>     GET	/weather/{city}	Fetch current weather for a city
>     POST	/weather/city	Fetch current weather by sending JSON body { "city": "city" }


GET http://localhost:8080/weather/city
POST http://localhost:8080/weather/city  (and pass the city name in json)

