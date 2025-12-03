package com.example.gestion_hotel.service.impl;

import com.example.gestion_hotel.entity.Chambre;
import com.example.gestion_hotel.repository.ChambreRepository;
import com.example.gestion_hotel.service.ChambreService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ChambreServiceImpl implements ChambreService {

    private final ChambreRepository chambreRepository;

    public ChambreServiceImpl(ChambreRepository chambreRepository) {
        this.chambreRepository = chambreRepository;
    }

    @Override
    public List<Chambre> getAllChambres() {
        return chambreRepository.findAll();
    }

    @Override
    public Chambre getChambreById(Long id) {
        Optional<Chambre> chambre = chambreRepository.findById(id);
        return chambre.orElse(null);
    }

    @Override
    public Chambre saveChambre(Chambre chambre) {
        // save() handles both creation and updating
        return chambreRepository.save(chambre);
    }

    @Override
    public void deleteChambre(Long id) {
        chambreRepository.deleteById(id);
    }
}
