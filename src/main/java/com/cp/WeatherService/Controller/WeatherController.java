package com.cp.WeatherService.Controller;

import com.cp.WeatherService.Entity.Weather;
import com.cp.WeatherService.Repository.WeatherRepository;
import com.cp.WeatherService.Service.CacheInspectionService;
import com.cp.WeatherService.Service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    @Autowired
    private WeatherService weatherService;

    @Autowired
    private WeatherRepository weatherRepository;

    @Autowired
    private CacheInspectionService cacheInspectionService;

    @GetMapping("/getCacheData")
    public void getCacheData() {
        cacheInspectionService.printCacheContents("weather");
    }

    @GetMapping
    //@PreAuthorize("hasAuthority('WEATHER_READ')")
    //@PreAuthorize("hasRole('USER')")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public String getWeather(@RequestParam String city)
    {
        return weatherService.getWeatherByCity(city);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('WEATHER_WRITE')")
    public Weather addWeather(@RequestBody Weather weather) {

        return weatherRepository.save(weather);
    }

    @GetMapping("/all")
    public List<Weather> getAllWeathers() {
        return weatherRepository.findAll();
    }

    @PutMapping("/{city}")
    public String updateWeather(@PathVariable String city, @RequestParam String weatherUpdate) {
        return weatherService.updateWeather(city, weatherUpdate);
    }

    @DeleteMapping("/{city}")
    @PreAuthorize("hasAuthority('WEATHER_DELETE')")
    public String deleteWeather(@PathVariable String city) {
        weatherService.deleteWeather(city);
        return "Weather data for " + city + " has been deleted and cache evicted";
    }

    @GetMapping("/health")
    public String getHealth() {
        return "healthy";
    }
}
