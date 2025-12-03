package com.example.gestion_hotel.service;

import com.example.gestion_hotel.entity.Chambre;
import java.util.List;

public interface ChambreService {
    List<Chambre> getAllChambres();
    Chambre getChambreById(Long id);
    Chambre saveChambre(Chambre chambre);  // create or update
    void deleteChambre(Long id);
}
