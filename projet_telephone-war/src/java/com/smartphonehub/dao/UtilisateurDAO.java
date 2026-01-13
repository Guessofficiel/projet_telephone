package com.smartphonehub.dao;

import com.smartphonehub.model.Utilisateur;

/**
 * Interface pour la gestion des utilisateurs (authentification).
 */
public interface UtilisateurDAO {
    Utilisateur authentifier(String nom, String motDePasse);

    Utilisateur trouverParNom(String nom);

    int inscrire(Utilisateur utilisateur);

    void mettreAJourDerniereConnexion(int userId);

    boolean existeParEmail(String email);

    boolean existeParNom(String nom);

    boolean existeParMotDePasse(String password);

    void mettreAJour(Utilisateur utilisateur);
}
