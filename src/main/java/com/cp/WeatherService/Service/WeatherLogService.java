package com.cp.WeatherService.Service;

import com.cp.WeatherService.Entity.WeatherLog;
import com.cp.WeatherService.Repository.WeatherLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class WeatherLogService {

    @Autowired
    private WeatherLogRepository weatherLogRepository;

    //When it comes to collection we can use @PostFilter instread of @PostAuthorize
    @PostAuthorize("returnObject.performedBy == authentication.name")
    public  WeatherLog getLogById(Long id) {
        return weatherLogRepository.findById(id).orElseThrow(() -> new RuntimeException("Log not found"));
    }

    public WeatherLog createLog(WeatherLog log) {
        return weatherLogRepository.save(log);
    }
}
