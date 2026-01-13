package com.smartphonehub.model;

/**
 * Classe de base pour tous les articles en vente.
 */
public class Article {
    protected int id;
    protected String nom;
    protected String description;
    protected double prix;
    protected int quantiteStock;
    protected String imageUrl;
    protected String type; // TELEPHONE or ACCESSOIRE

    public Article() {
    }

    public Article(int id, String nom, String description, double prix, int quantiteStock, String imageUrl,
            String type) {
        this.id = id;
        this.nom = nom;
        this.description = description;
        this.prix = prix;
        this.quantiteStock = quantiteStock;
        this.imageUrl = imageUrl;
        this.type = type;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public int getQuantiteStock() {
        return quantiteStock;
    }

    public void setQuantiteStock(int quantiteStock) {
        this.quantiteStock = quantiteStock;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    // Safe getters for JSP EL to avoid PropertyNotFoundException on non-telephone
    // articles
    public String getMarque() {
        return "";
    }

    public String getModele() {
        return "";
    }

    public String getRam() {
        return "";
    }

    public String getStockage() {
        return "";
    }
}
