package com.example.weather;

import com.example.weather.client.WeatherServiceClient;
import com.example.weather.model.WeatherResponse;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@ApplicationScoped
public class ActivityService {

    @RestClient
    WeatherServiceClient weatherClient;

    public String getRecommendation(double lat, double lon) {

        WeatherResponse response =
                weatherClient.getCurrentWeather(lat, lon, true);

        double temp = response.currentWeather().temperature();
        int weatherCode = response.currentWeather().weatherCode();

        if (weatherCode >= 51) {
            return "Stay home and read a book";
        }

        if (temp > 25 && weatherCode == 0) {
            return "Go to the beach";
        }

        if (temp >= 15 && temp <= 25 &&
                (weatherCode == 0 || weatherCode == 1)) {
            return "Go for a hike";
        }

        if (temp < 15) {
            return "Visit a museum";
        }

        return "Go for a walk";
    }

    public String applyAnomalyLogic(double temp,
                                    int weatherCode,
                                    String recommendation) {

        double baseScore =
                (temp * 0.8) + (weatherCode * 0.2);

        int score = (int) baseScore;

        if ((weatherCode & 1) == 1) {
            score ^= 0x0F;
        }

        if (isTwinPrime(score)) {
            return new StringBuilder(recommendation)
                    .reverse()
                    .toString();
        }

        return recommendation;
    }

    private boolean isTwinPrime(int n) {
        return isPrime(n)
                && (isPrime(n - 2) || isPrime(n + 2));
    }

    private boolean isPrime(int n) {

        if (n < 2) {
            return false;
        }

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }
}