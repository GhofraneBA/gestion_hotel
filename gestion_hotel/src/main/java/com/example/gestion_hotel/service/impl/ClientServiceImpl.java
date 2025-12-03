package com.example.gestion_hotel.service.impl;

import com.example.gestion_hotel.entity.Client;
import com.example.gestion_hotel.repository.ClientRepository;
import com.example.gestion_hotel.service.ClientService;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    @Autowired
    private ClientRepository repo;

    @Override
    public Client add(Client c) {
        return repo.save(c);
    }

    @Override
    public List<Client> getAll() {
        return repo.findAll();
    }

    @Override
    public Client getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found"));
    }

    @Override
    public Client update(Long id, Client c) {
        Client existing = getById(id);

        existing.setNom(c.getNom());
        existing.setPrenom(c.getPrenom());
        existing.setEmail(c.getEmail());
        existing.setTelephone(c.getTelephone());

        return repo.save(existing);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
