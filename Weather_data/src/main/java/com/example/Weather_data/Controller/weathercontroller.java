package com.example.Weather_data.Controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Weather_data.Entity.weatherentity;
import com.example.Weather_data.Service.weatherservice;

@RestController
@RequestMapping("/api/weather")
@CrossOrigin(origins = "*")
public class weathercontroller {
    
    @Autowired
    private weatherservice weatherService;
    
    @GetMapping("/month/{month}/year/{year}")
    public ResponseEntity<List<weatherentity>> getByMonthYear(@PathVariable Integer month, @PathVariable Integer year) {
        List<weatherentity> data = weatherService.getWeatherByMonthAndYear(month, year);
        return ResponseEntity.ok(data);
    }
    
    @GetMapping("/date/{date}")
    public ResponseEntity<List<weatherentity>> getByDate(@PathVariable String date) {
        List<weatherentity> data = weatherService.getWeatherByDate(LocalDate.parse(date));
        return ResponseEntity.ok(data);
    }
    
    @GetMapping("/year/{year}")
    public ResponseEntity<List<weatherentity>> getByYear(@PathVariable Integer year) {
        List<weatherentity> data = weatherService.getWeatherByYear(year);
        return ResponseEntity.ok(data);
    }
    
    @PostMapping
    public ResponseEntity<weatherentity> addWeather(@RequestBody weatherentity weather) {
        weatherentity saved = weatherService.saveWeather(weather);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    
    @PostMapping("/batch")
    public ResponseEntity<List<weatherentity>> addBatch(@RequestBody List<weatherentity> weatherList) {
        List<weatherentity> saved = weatherService.saveAllWeather(weatherList);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    
    @GetMapping("/all")
    public ResponseEntity<List<weatherentity>> getAll() {
        List<weatherentity> data = weatherService.getAllWeather();
        return ResponseEntity.ok(data);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        weatherService.deleteWeather(id);
        return ResponseEntity.ok("Deleted successfully");
    }
    
    @GetMapping("/filter/condition/{condition}")
    public ResponseEntity<List<weatherentity>> filterByCondition(@PathVariable String condition) {
        List<weatherentity> data = weatherService.filterByCondition(condition);
        return ResponseEntity.ok(data);
    }
    
    @GetMapping("/filter/temperature")
    public ResponseEntity<List<weatherentity>> filterByTemperature(
            @RequestParam Double minTemp,
            @RequestParam Double maxTemp) {
        List<weatherentity> data = weatherService.filterByTemperature(minTemp, maxTemp);
        return ResponseEntity.ok(data);
    }
    
    @GetMapping("/filter/humidity")
    public ResponseEntity<List<weatherentity>> filterByHumidity(
            @RequestParam Double minHumidity,
            @RequestParam Double maxHumidity) {
        List<weatherentity> data = weatherService.filterByHumidity(minHumidity, maxHumidity);
        return ResponseEntity.ok(data);
    }
    
    @GetMapping("/filter/pressure")
    public ResponseEntity<List<weatherentity>> filterByPressure(
            @RequestParam Double minPressure,
            @RequestParam Double maxPressure) {
        List<weatherentity> data = weatherService.filterByPressure(minPressure, maxPressure);
        return ResponseEntity.ok(data);
    }
    
    @GetMapping("/filter/temp-condition")
    public ResponseEntity<List<weatherentity>> filterByTempAndCondition(
            @RequestParam Double minTemp,
            @RequestParam Double maxTemp,
            @RequestParam String condition) {
        List<weatherentity> data = weatherService.filterByTemperatureAndCondition(minTemp, maxTemp, condition);
        return ResponseEntity.ok(data);
    }
    
    @GetMapping("/filter/date-temp")
    public ResponseEntity<List<weatherentity>> filterByDateAndTemp(
            @RequestParam String startDate,
            @RequestParam String endDate,
            @RequestParam Double minTemp,
            @RequestParam Double maxTemp) {
        List<weatherentity> data = weatherService.filterByDateRangeAndTemperature(
            LocalDate.parse(startDate), 
            LocalDate.parse(endDate), 
            minTemp, 
            maxTemp);
        return ResponseEntity.ok(data);
    }
    
    @GetMapping("/sort/temperature/asc")
    public ResponseEntity<List<weatherentity>> sortByTemperatureAsc() {
        List<weatherentity> data = weatherService.sortByTemperatureAscending();
        return ResponseEntity.ok(data);
    }
    
    @GetMapping("/sort/temperature/desc")
    public ResponseEntity<List<weatherentity>> sortByTemperatureDesc() {
        List<weatherentity> data = weatherService.sortByTemperatureDescending();
        return ResponseEntity.ok(data);
    }
    
    @GetMapping("/sort/humidity/asc")
    public ResponseEntity<List<weatherentity>> sortByHumidityAsc() {
        List<weatherentity> data = weatherService.sortByHumidityAscending();
        return ResponseEntity.ok(data);
    }
    
    @GetMapping("/sort/humidity/desc")
    public ResponseEntity<List<weatherentity>> sortByHumidityDesc() {
        List<weatherentity> data = weatherService.sortByHumidityDescending();
        return ResponseEntity.ok(data);
    }
    
    @GetMapping("/sort/pressure/asc")
    public ResponseEntity<List<weatherentity>> sortByPressureAsc() {
        List<weatherentity> data = weatherService.sortByPressureAscending();
        return ResponseEntity.ok(data);
    }
    
    @GetMapping("/sort/pressure/desc")
    public ResponseEntity<List<weatherentity>> sortByPressureDesc() {
        List<weatherentity> data = weatherService.sortByPressureDescending();
        return ResponseEntity.ok(data);
    }
    
    @GetMapping("/sort/date/asc")
    public ResponseEntity<List<weatherentity>> sortByDateAsc() {
        List<weatherentity> data = weatherService.sortByDateAscending();
        return ResponseEntity.ok(data);
    }
    
    @GetMapping("/sort/date/desc")
    public ResponseEntity<List<weatherentity>> sortByDateDesc() {
        List<weatherentity> data = weatherService.sortByDateDescending();
        return ResponseEntity.ok(data);
    }
}
