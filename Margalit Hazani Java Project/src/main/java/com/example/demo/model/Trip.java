package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "trips")
public class Trip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String destination;
    private LocalDate startDate;
    private LocalDate endDate;
    private double price;
    private int maxCapacity;
    private int enrolledPassengers;
    private TripStatus status;

    public Trip() {
    }

    public Trip(Long id, String destination, LocalDate startDate, LocalDate endDate, double price, int maxCapacity, int enrolledPassengers,TripStatus status) {
        this.id = id;
        this.destination = destination;
        this.startDate = startDate;
        this.endDate = endDate;
        this.price = price;
        this.maxCapacity = maxCapacity;
        this.enrolledPassengers = enrolledPassengers;
        this.status = status;
    }

    // גטרים וסטרים
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getMaxCapacity() { return maxCapacity; }
    public void setMaxCapacity(int maxCapacity) { this.maxCapacity = maxCapacity; }

    public int getEnrolledPassengers() { return enrolledPassengers; }
    public void setEnrolledPassengers(int enrolledPassengers) { this.enrolledPassengers = enrolledPassengers; }
    public TripStatus getStatus() { return status; }
    public void setStatus(TripStatus status) { this.status = status; }
}