package com.example.gestion_hotel.service;

import com.example.gestion_hotel.entity.Chambre;
import com.example.gestion_hotel.entity.Reservation;

import java.util.List;

public interface ReservationService {
    List<Reservation> getAllReservations();
    Reservation getReservationById(Long id);
    Reservation saveReservation(Reservation reservation);
    void deleteReservation(Long id);
}
