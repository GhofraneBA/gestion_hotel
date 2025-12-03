package com.example.gestion_hotel.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.time.LocalDate;

@Entity
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dateDebut;
    private LocalDate dateFin;
    private int nbPersonnes;
    private String statut;

    @ManyToOne
    private Client client;

    @ManyToOne
    private Chambre chambre;

    public Reservation() {}

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public LocalDate getDateDebut() { return dateDebut; }

    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }

    public LocalDate getDateFin() { return dateFin; }

    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }

    public int getNbPersonnes() { return nbPersonnes; }

    public void setNbPersonnes(int nbPersonnes) { this.nbPersonnes = nbPersonnes; }

    public String getStatut() { return statut; }

    public void setStatut(String statut) { this.statut = statut; }

    public Client getClient() { return client; }

    public void setClient(Client client) { this.client = client; }

    public Chambre getChambre() { return chambre; }

    public void setChambre(Chambre chambre) { this.chambre = chambre; }
}
