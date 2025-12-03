package com.example.gestion_hotel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.gestion_hotel.entity.Chambre;

public interface ChambreRepository extends JpaRepository<Chambre, Long> { }
