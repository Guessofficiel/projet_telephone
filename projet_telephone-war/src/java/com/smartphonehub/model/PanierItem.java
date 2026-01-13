package com.smartphonehub.model;

import java.io.Serializable;

public class PanierItem implements Serializable {
    private Article article;
    private int quantite;

    public PanierItem() {
    }

    public PanierItem(Article article, int quantite) {
        this.article = article;
        this.quantite = quantite;
    }

    public Article getArticle() {
        return article;
    }

    public void setArticle(Article article) {
        this.article = article;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public double getTotalPrix() {
        return article.getPrix() * quantite;
    }
}
