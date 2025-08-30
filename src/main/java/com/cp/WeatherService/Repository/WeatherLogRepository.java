package com.cp.WeatherService.Repository;

import com.cp.WeatherService.Entity.WeatherLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface WeatherLogRepository extends JpaRepository<WeatherLog, Long> {

}
