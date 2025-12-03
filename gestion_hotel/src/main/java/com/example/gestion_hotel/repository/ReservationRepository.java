package com.example.gestion_hotel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.gestion_hotel.entity.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation, Long> { }
