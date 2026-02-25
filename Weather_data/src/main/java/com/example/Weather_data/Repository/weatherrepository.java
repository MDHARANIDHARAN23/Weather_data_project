package com.example.Weather_data.Repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.Weather_data.Entity.weatherentity;

@Repository
public interface weatherrepository extends JpaRepository<weatherentity, Long> {
    
    List<weatherentity> findByMonthAndYear(Integer month, Integer year);
    
    List<weatherentity> findByDate(LocalDate date);
    
    List<weatherentity> findByDateBetween(LocalDate startDate, LocalDate endDate);
    
    List<weatherentity> findByYear(Integer year);
    
    List<weatherentity> findByCondition(String condition);
    
    List<weatherentity> findByTemperatureBetween(Double minTemp, Double maxTemp);
    
    List<weatherentity> findByHumidityBetween(Double minHumidity, Double maxHumidity);
    
    List<weatherentity> findByPressureBetween(Double minPressure, Double maxPressure);
    
    @Query("SELECT w FROM weatherentity w ORDER BY w.temperature ASC")
    List<weatherentity> findAllSortedByTemperatureAsc();
    
    @Query("SELECT w FROM weatherentity w ORDER BY w.temperature DESC")
    List<weatherentity> findAllSortedByTemperatureDesc();
    
    @Query("SELECT w FROM weatherentity w ORDER BY w.humidity ASC")
    List<weatherentity> findAllSortedByHumidityAsc();
    
    @Query("SELECT w FROM weatherentity w ORDER BY w.humidity DESC")
    List<weatherentity> findAllSortedByHumidityDesc();
    
    @Query("SELECT w FROM weatherentity w ORDER BY w.pressure ASC")
    List<weatherentity> findAllSortedByPressureAsc();
    
    @Query("SELECT w FROM weatherentity w ORDER BY w.pressure DESC")
    List<weatherentity> findAllSortedByPressureDesc();
    
    @Query("SELECT w FROM weatherentity w ORDER BY w.date ASC")
    List<weatherentity> findAllSortedByDateAsc();
    
    @Query("SELECT w FROM weatherentity w ORDER BY w.date DESC")
    List<weatherentity> findAllSortedByDateDesc();
    
    @Query("SELECT w FROM weatherentity w WHERE w.temperature BETWEEN :minTemp AND :maxTemp AND w.condition = :condition")
    List<weatherentity> findByTemperatureRangeAndCondition(@Param("minTemp") Double minTemp, @Param("maxTemp") Double maxTemp, @Param("condition") String condition);
    
    @Query("SELECT w FROM weatherentity w WHERE w.date BETWEEN :startDate AND :endDate AND w.temperature BETWEEN :minTemp AND :maxTemp")
    List<weatherentity> findByDateRangeAndTemperatureRange(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate, @Param("minTemp") Double minTemp, @Param("maxTemp") Double maxTemp);
}