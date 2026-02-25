package com.example.Weather_data.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Weather_data.Entity.weatherentity;
import com.example.Weather_data.Repository.weatherrepository;

@Service
public class weatherservice {
    
    @Autowired
    private weatherrepository weatherRepository;
    
    public List<weatherentity> getWeatherByMonthAndYear(Integer month, Integer year) {
        return weatherRepository.findByMonthAndYear(month, year);
    }
    
    public List<weatherentity> getWeatherByDate(LocalDate date) {
        return weatherRepository.findByDate(date);
    }
    
    public List<weatherentity> getWeatherByDateRange(LocalDate startDate, LocalDate endDate) {
        return weatherRepository.findByDateBetween(startDate, endDate);
    }
    
    public List<weatherentity> getWeatherByYear(Integer year) {
        return weatherRepository.findByYear(year);
    }
    
    public weatherentity saveWeather(weatherentity weather) {
        return weatherRepository.save(weather);
    }
    
    public List<weatherentity> saveAllWeather(List<weatherentity> weatherList) {
        return weatherRepository.saveAll(weatherList);
    }
    
    public List<weatherentity> getAllWeather() {
        return weatherRepository.findAll();
    }
    
    public void deleteWeather(Long id) {
        weatherRepository.deleteById(id);
    }
    
    public List<weatherentity> filterByCondition(String condition) {
        return weatherRepository.findByCondition(condition);
    }
    
    public List<weatherentity> filterByTemperature(Double minTemp, Double maxTemp) {
        return weatherRepository.findByTemperatureBetween(minTemp, maxTemp);
    }
    
    public List<weatherentity> filterByHumidity(Double minHumidity, Double maxHumidity) {
        return weatherRepository.findByHumidityBetween(minHumidity, maxHumidity);
    }
    
    public List<weatherentity> filterByPressure(Double minPressure, Double maxPressure) {
        return weatherRepository.findByPressureBetween(minPressure, maxPressure);
    }
    
    public List<weatherentity> filterByTemperatureAndCondition(Double minTemp, Double maxTemp, String condition) {
        return weatherRepository.findByTemperatureRangeAndCondition(minTemp, maxTemp, condition);
    }
    
    public List<weatherentity> filterByDateRangeAndTemperature(LocalDate startDate, LocalDate endDate, Double minTemp, Double maxTemp) {
        return weatherRepository.findByDateRangeAndTemperatureRange(startDate, endDate, minTemp, maxTemp);
    }
    
    public List<weatherentity> sortByTemperatureAscending() {
        return weatherRepository.findAllSortedByTemperatureAsc();
    }
    
    public List<weatherentity> sortByTemperatureDescending() {
        return weatherRepository.findAllSortedByTemperatureDesc();
    }
    
    public List<weatherentity> sortByHumidityAscending() {
        return weatherRepository.findAllSortedByHumidityAsc();
    }
    
    public List<weatherentity> sortByHumidityDescending() {
        return weatherRepository.findAllSortedByHumidityDesc();
    }
    
    public List<weatherentity> sortByPressureAscending() {
        return weatherRepository.findAllSortedByPressureAsc();
    }
    
    public List<weatherentity> sortByPressureDescending() {
        return weatherRepository.findAllSortedByPressureDesc();
    }
    
    public List<weatherentity> sortByDateAscending() {
        return weatherRepository.findAllSortedByDateAsc();
    }
    
    public List<weatherentity> sortByDateDescending() {
        return weatherRepository.findAllSortedByDateDesc();
    }
}

