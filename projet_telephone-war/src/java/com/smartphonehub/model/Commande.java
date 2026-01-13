package com.smartphonehub.model;

import java.sql.Timestamp;

public class Commande {
    private int id;
    private int articleId;
    private int utilisateurId;
    private Timestamp dateCommande;
    private double montantPaye;

    // Jointures pour l'affichage (optionnel)
    private String nomArticle;
    private String nomUtilisateur;

    public Commande() {
    }

    public Commande(int id, int articleId, int utilisateurId, Timestamp dateCommande, double montantPaye) {
        this.id = id;
        this.articleId = articleId;
        this.utilisateurId = utilisateurId;
        this.dateCommande = dateCommande;
        this.montantPaye = montantPaye;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getArticleId() {
        return articleId;
    }

    public void setArticleId(int articleId) {
        this.articleId = articleId;
    }

    public int getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(int utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public Timestamp getDateCommande() {
        return dateCommande;
    }

    public void setDateCommande(Timestamp dateCommande) {
        this.dateCommande = dateCommande;
    }

    public double getMontantPaye() {
        return montantPaye;
    }

    public void setMontantPaye(double montantPaye) {
        this.montantPaye = montantPaye;
    }

    public String getNomArticle() {
        return nomArticle;
    }

    public void setNomArticle(String nomArticle) {
        this.nomArticle = nomArticle;
    }

    public String getNomUtilisateur() {
        return nomUtilisateur;
    }

    public void setNomUtilisateur(String nomUtilisateur) {
        this.nomUtilisateur = nomUtilisateur;
    }
}
