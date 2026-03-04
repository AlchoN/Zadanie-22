package com.example.weather.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.weather.model.Geodata;

@Repository
public interface GeodataRepository extends JpaRepository<Geodata, Long> {
    Optional<Geodata> findByName(String name);
}
