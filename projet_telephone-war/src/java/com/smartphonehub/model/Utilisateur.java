package com.smartphonehub.model;

/**
 * Classe représentant un utilisateur administrateur du système.
 */
public class Utilisateur {
    private int id;
    private String nom;
    private String email;
    private String motDePasse;
    private String role; // Toujours 'ADMIN'
    private String nomComplet;
    private String telephone;
    private String adresse;
    private java.sql.Timestamp dateCreation;
    private java.sql.Timestamp derniereConnexion;
    private boolean actif;

    // Constructeur vide
    public Utilisateur() {
    }

    // Constructeur complet
    public Utilisateur(int id, String nom, String email, String motDePasse, String role, String nomComplet,
            String telephone, String adresse, java.sql.Timestamp dateCreation, java.sql.Timestamp derniereConnexion,
            boolean actif) {
        this.id = id;
        this.nom = nom;
        this.email = email;
        this.motDePasse = motDePasse;
        this.role = role;
        this.nomComplet = nomComplet;
        this.telephone = telephone;
        this.adresse = adresse;
        this.dateCreation = dateCreation;
        this.derniereConnexion = derniereConnexion;
        this.actif = actif;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getNomComplet() {
        return nomComplet;
    }

    public void setNomComplet(String nomComplet) {
        this.nomComplet = nomComplet;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public java.sql.Timestamp getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(java.sql.Timestamp dateCreation) {
        this.dateCreation = dateCreation;
    }

    public java.sql.Timestamp getDerniereConnexion() {
        return derniereConnexion;
    }

    public void setDerniereConnexion(java.sql.Timestamp derniereConnexion) {
        this.derniereConnexion = derniereConnexion;
    }

    public boolean isActif() {
        return actif;
    }

    public void setActif(boolean actif) {
        this.actif = actif;
    }
}
