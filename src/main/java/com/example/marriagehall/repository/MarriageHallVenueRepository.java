package com.example.marriagehall.repository;

import com.example.marriagehall.entity.MarriageHall;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MarriageHallVenueRepository extends JpaRepository<MarriageHall, Integer> {
    boolean existsByHallNameIgnoreCase(String hallName);
}