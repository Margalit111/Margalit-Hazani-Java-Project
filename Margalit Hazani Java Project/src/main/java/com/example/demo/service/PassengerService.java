package com.example.demo.service;

import com.example.demo.model.Passenger;
import com.example.demo.repository.PassengerRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PassengerService {

    private final PassengerRepository passengerRepository;

    public PassengerService(PassengerRepository passengerRepository) {
        this.passengerRepository = passengerRepository;
    }

    public Passenger createPassenger(Passenger passenger) {
        Passenger savedPassenger = passengerRepository.save(passenger);
        sendWelcomeEmail(savedPassenger.getFirstName(), savedPassenger.getEmail());
        return savedPassenger;
    }

    public List<Passenger> getAllPassengers() {
        return passengerRepository.findAll();
    }

    public Optional<Passenger> getPassengerById(Long id) {
        return passengerRepository.findById(id);
    }

 
    @Async
    public void sendWelcomeEmail(String name, String email) {
        try {
            System.out.println("Thread [" + Thread.currentThread().getName() + "] - מתחיל לשלוח מייל ל-" + name);
            Thread.sleep(3000);
            System.out.println("Thread [" + Thread.currentThread().getName() + "] - המייל נשלח בהצלחה ל-" + email);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}