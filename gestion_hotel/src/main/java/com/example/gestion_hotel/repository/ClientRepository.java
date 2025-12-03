package com.example.gestion_hotel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.gestion_hotel.entity.Client;
import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Long> {
    Optional<Client> findByUserId(Long userId);
}
