package com.example.gestion_hotel.controller;

import com.example.gestion_hotel.entity.*;
import com.example.gestion_hotel.repository.ClientRepository;
import com.example.gestion_hotel.repository.ChambreRepository;
import com.example.gestion_hotel.service.ReservationService;
import com.example.gestion_hotel.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@CrossOrigin(origins = "http://localhost:4200")
public class ReservationController {

    private final ReservationService reservationService;
    private final ClientRepository clientRepository;
    private final ChambreRepository chambreRepository;
    private final UserService userService;

    public ReservationController(ReservationService reservationService,
                                 ClientRepository clientRepository,
                                 ChambreRepository chambreRepository,
                                 UserService userService) {
        this.reservationService = reservationService;
        this.clientRepository = clientRepository;
        this.chambreRepository = chambreRepository;
        this.userService = userService;
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<Reservation> getAllReservations() {
        return reservationService.getAllReservations();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reservation> getReservationById(@PathVariable Long id) {
        Reservation reservation = reservationService.getReservationById(id);
        return reservation != null ? ResponseEntity.ok(reservation) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<?> createReservation(@RequestBody ReservationRequest request) {
        try {
            // Find or create Client from User ID
            Client client = clientRepository.findByUserId(request.getClientId())
                    .orElseGet(() -> {
                        // Create Client from User
                        User user = userService.getUserById(request.getClientId());
                        if (user == null) {
                            throw new RuntimeException("User not found");
                        }
                        Client newClient = new Client();
                        newClient.setUserId(user.getId());
                        newClient.setNom(user.getUsername());
                        newClient.setEmail(user.getUsername() + "@example.com");
                        return clientRepository.save(newClient);
                    });

            // Find Chambre
            Chambre chambre = chambreRepository.findById(request.getRoomId())
                    .orElseThrow(() -> new RuntimeException("Chambre not found"));

            // Create Reservation
            Reservation reservation = new Reservation();
            reservation.setClient(client);
            reservation.setChambre(chambre);
            reservation.setDateDebut(request.getDateDebut());
            reservation.setDateFin(request.getDateFin());
            reservation.setNbPersonnes(request.getNbPersonnes() != null ? request.getNbPersonnes() : 1);
            reservation.setStatut("CONFIRMEE");

            return ResponseEntity.ok(reservationService.saveReservation(reservation));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error creating reservation: " + e.getMessage());
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Reservation> updateReservation(@PathVariable Long id, @RequestBody Reservation reservationDetails) {
        Reservation reservation = reservationService.getReservationById(id);
        if (reservation == null) return ResponseEntity.notFound().build();

        reservation.setClient(reservationDetails.getClient());
        reservation.setChambre(reservationDetails.getChambre());
        reservation.setDateDebut(reservationDetails.getDateDebut());
        reservation.setDateFin(reservationDetails.getDateFin());
        // add other fields if any

        return ResponseEntity.ok(reservationService.saveReservation(reservation));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteReservation(@PathVariable Long id) {
        reservationService.deleteReservation(id);
        return ResponseEntity.noContent().build();
    }
}
