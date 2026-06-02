package com.example.weather.client;

import com.example.weather.model.WeatherResponse;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient(configKey = "weather-api")
public interface WeatherServiceClient {

    @GET
    @Path("/v1/forecast")
    WeatherResponse getCurrentWeather(
            @QueryParam("latitude") double lat,
            @QueryParam("longitude") double lon,
            @QueryParam("current_weather") boolean currentWeather
    );
}