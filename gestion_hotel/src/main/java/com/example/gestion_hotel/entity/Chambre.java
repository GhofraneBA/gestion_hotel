package com.example.gestion_hotel.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Chambre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numero;
    private String type;
    private double prixNuit;
    private String etat;
    private String imageUrl;

    public Chambre() {}

    // Getters & Setters
    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getNumero() { return numero; }

    public void setNumero(String numero) { this.numero = numero; }

    public String getType() { return type; }

    public void setType(String type) { this.type = type; }

    public double getPrixNuit() { return prixNuit; }

    public void setPrixNuit(double prixNuit) { this.prixNuit = prixNuit; }

    public String getEtat() { return etat; }

    public void setEtat(String etat) { this.etat = etat; }

    public String getImageUrl() { return imageUrl; }

    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}
