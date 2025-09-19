package com.example.consumer.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.consumer.entity.SensorReading;

public interface SensorRepository extends JpaRepository<SensorReading, Long> {

}