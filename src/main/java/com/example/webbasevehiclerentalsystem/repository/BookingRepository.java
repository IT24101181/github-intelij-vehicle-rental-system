package com.example.webbasevehiclerentalsystem.repository;

import com.example.webbasevehiclerentalsystem.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
}