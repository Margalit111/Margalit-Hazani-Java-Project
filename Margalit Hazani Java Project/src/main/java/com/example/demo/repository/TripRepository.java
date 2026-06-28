package com.example.demo.repository;

import com.example.demo.model.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TripRepository extends JpaRepository<Trip, Long> {
    // כאן נקבל אוטומטית פקודות כמו שמירה, מחיקה ושליפה מהמסד נתונים
}