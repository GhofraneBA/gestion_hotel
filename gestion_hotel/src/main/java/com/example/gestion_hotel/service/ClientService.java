package com.example.gestion_hotel.service;


import com.example.gestion_hotel.entity.Client;
import java.util.List;

public interface ClientService {

    Client add(Client c);
    List<Client> getAll();
    Client getById(Long id);
    Client update(Long id, Client c);
    void delete(Long id);
}
