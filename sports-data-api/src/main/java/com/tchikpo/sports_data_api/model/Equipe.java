package com.tchikpo.sports_data_api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "equipes")
public class Equipe {

    @Id
    @Column(name = "\"idTeam\"")
    private String idTeam;

    @Column(name = "\"strTeam\"")
    private String nom;

    @Column(name = "\"strStadium\"")
    private String stade;

    @Column(name = "\"strCountry\"")
    private String pays;

    // Getters et setters (inchangés)
    public String getIdTeam() { return idTeam; }
    public void setIdTeam(String idTeam) { this.idTeam = idTeam; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getStade() { return stade; }
    public void setStade(String stade) { this.stade = stade; }
    public String getPays() { return pays; }
    public void setPays(String pays) { this.pays = pays; }
}