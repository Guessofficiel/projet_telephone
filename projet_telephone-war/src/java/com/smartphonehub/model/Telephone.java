package com.smartphonehub.model;

/**
 * Classe spécifique pour les téléphones, héritant d'Article.
 */
public class Telephone extends Article {
    private String marque;
    private String modele;
    private String ram;
    private String stockage;

    public Telephone() {
        super();
        this.type = "TELEPHONE";
    }

    public Telephone(int id, String nom, String description, double prix, int quantiteStock, String imageUrl, 
                     String marque, String modele, String ram, String stockage) {
        super(id, nom, description, prix, quantiteStock, imageUrl, "TELEPHONE");
        this.marque = marque;
        this.modele = modele;
        this.ram = ram;
        this.stockage = stockage;
    }

    // Getters et Setters
    public String getMarque() { return marque; }
    public void setMarque(String marque) { this.marque = marque; }

    public String getModele() { return modele; }
    public void setModele(String modele) { this.modele = modele; }

    public String getRam() { return ram; }
    public void setRam(String ram) { this.ram = ram; }

    public String getStockage() { return stockage; }
    public void setStockage(String stockage) { this.stockage = stockage; }
}
