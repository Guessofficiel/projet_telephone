package com.smartphonehub.dao;

import com.smartphonehub.model.Commande;
import java.util.List;

public interface CommandeDAO {
    void placerCommande(Commande commande) throws java.sql.SQLException;

    List<Commande> listerCommandesParUtilisateur(int utilisateurId);

    int compterTotalCommandes();
}
