package com.smartphonehub.controller;

import com.smartphonehub.dao.ArticleDAO;
import com.smartphonehub.dao.ArticleDAOImpl;
import com.smartphonehub.dao.CommandeDAO;
import com.smartphonehub.dao.CommandeDAOImpl;
import com.smartphonehub.model.Article;
import com.smartphonehub.model.Commande;
import com.smartphonehub.model.Utilisateur;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/commande")
public class CommandeServlet extends HttpServlet {
    private ArticleDAO articleDAO;
    private CommandeDAO commandeDAO;

    @Override
    public void init() throws ServletException {
        articleDAO = new ArticleDAOImpl();
        commandeDAO = new CommandeDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("utilisateur") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        if ("acheter".equals(action)) {
            try {
                int articleId = Integer.parseInt(request.getParameter("id"));
                Article article = articleDAO.trouverArticleParId(articleId);
                if (article != null) {
                    request.setAttribute("article", article);
                    request.getRequestDispatcher("formulaireAchat.jsp").forward(request, response);
                } else {
                    response.sendRedirect("articles?action=liste&error=Article introuvable");
                }
            } catch (Exception e) {
                e.printStackTrace();
                response.sendRedirect("articles?action=liste&error=Erreur");
            }
        } else if ("validerPanier".equals(action)) {
            traiterCommandePanier(request, response, session);
        } else {
            response.sendRedirect("articles?action=liste");
        }
    }

    private void traiterCommandePanier(HttpServletRequest request, HttpServletResponse response, HttpSession session)
            throws ServletException, IOException {
        Utilisateur user = (Utilisateur) session.getAttribute("utilisateur");
        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // Sync user ID if needed
        if (user.getId() == 0) {
            com.smartphonehub.dao.UtilisateurDAO utilisateurDAO = new com.smartphonehub.dao.UtilisateurDAOImpl();
            Utilisateur refreshUser = utilisateurDAO.trouverParNom(user.getNom());
            if (refreshUser != null) {
                user = refreshUser;
                session.setAttribute("utilisateur", user);
            }
        }

        java.util.List<com.smartphonehub.model.PanierItem> panier = (java.util.List<com.smartphonehub.model.PanierItem>) session
                .getAttribute("panier");
        if (panier == null || panier.isEmpty()) {
            response.sendRedirect("panier?action=voir&error=Panier vide");
            return;
        }

        try {
            double totalGlobal = 0;
            for (com.smartphonehub.model.PanierItem item : panier) {
                // Refresh article from DB to check stock
                Article dbArticle = articleDAO.trouverArticleParId(item.getArticle().getId());

                // For each unit quantity (simple approach: create 1 order per unit OR 1 order
                // per item line?
                // DB schema has no quantity in Commande. Assuming 1 entry = 1 unit sold or
                // modifying Commande?
                // The current Commande model is simple: id, article_id, client_id, total, date.
                // It implies 1 row = 1 transaction. If I buy 2 phones, I can create 2 rows or 1
                // row with total price?
                // Let's create 1 row per PanierItem (item line) with total price for that line.
                // WAIT: If I create 1 row with quantity > 1, I lose track of stock decrement
                // count if I don't store quantity in Commande.
                // BUT current database schema for 'commandes' does NOT have 'quantite'.
                // So strictly speaking, to record selling 2 phones, I should insert 2 rows OR
                // assume 'montant' covers it.
                // Correct stock decrement is key.

                // Strategy: Create 1 Commande entry per PanierItem, assuming 'montant' reflects
                // Quantity * UnitPrice.
                // And decrement stock by Quantity.
                // This is a reasonable compromise for V1/V2 without changing DB schema.

                if (dbArticle.getQuantiteStock() >= item.getQuantite()) {
                    Commande commande = new Commande();
                    commande.setArticleId(item.getArticle().getId());
                    commande.setUtilisateurId(user.getId());
                    commande.setMontantPaye(item.getTotalPrix());

                    commandeDAO.placerCommande(commande);

                    // Update Stock
                    dbArticle.setQuantiteStock(dbArticle.getQuantiteStock() - item.getQuantite());
                    articleDAO.modifierArticle(dbArticle);

                    totalGlobal += item.getTotalPrix();
                }
            }

            // Pass data to receipt
            request.setAttribute("panierValide", new java.util.ArrayList<>(panier));
            request.setAttribute("totalGlobal", totalGlobal);
            request.setAttribute("user", user);
            request.setAttribute("dateDuJour", new java.util.Date());

            // Clear cart
            panier.clear();

            request.getRequestDispatcher("recuPanier.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("panier?action=voir&error=Erreur traitement commande");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("utilisateur") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        Utilisateur user = (Utilisateur) session.getAttribute("utilisateur");
        if (user.getId() == 0) {
            // Sync user ID from DB by Name if missing
            com.smartphonehub.dao.UtilisateurDAO utilisateurDAO = new com.smartphonehub.dao.UtilisateurDAOImpl();
            Utilisateur refreshUser = utilisateurDAO.trouverParNom(user.getNom());
            if (refreshUser != null) {
                user = refreshUser;
                session.setAttribute("utilisateur", user);
            }
        }

        try {
            int articleId = Integer.parseInt(request.getParameter("articleId"));
            double montantEntre = Double.parseDouble(request.getParameter("montant"));

            Article article = articleDAO.trouverArticleParId(articleId);
            if (article == null) {
                response.sendRedirect("articles?action=liste&error=Article introuvable");
                return;
            }

            // Vérification du montant (tolérance simple pour les doubles)
            if (Math.abs(montantEntre - article.getPrix()) > 0.01) {
                request.setAttribute("article", article);
                request.setAttribute("error", "Le montant saisi (" + montantEntre
                        + " FCFA) ne correspond pas au prix de l'article (" + article.getPrix() + " FCFA).");
                request.getRequestDispatcher("formulaireAchat.jsp").forward(request, response);
                return;
            }

            // Enregistrement de la commande
            Commande commande = new Commande();
            commande.setArticleId(articleId);
            commande.setUtilisateurId(user.getId());
            commande.setMontantPaye(montantEntre);

            commandeDAO.placerCommande(commande);

            // Mise à jour du stock (optionnel mais recommandé)
            article.setQuantiteStock(article.getQuantiteStock() - 1);
            articleDAO.modifierArticle(article);

            // Redirection vers le reçu
            request.setAttribute("commande", commande); // Note: l'ID ne sera pas récupéré ici sans modif DAO mais on a
                                                        // les autres infos
            request.setAttribute("article", article);
            request.setAttribute("user", user);
            request.setAttribute("dateDuJour", new java.util.Date());

            request.getRequestDispatcher("recuAchat.jsp").forward(request, response);

        } catch (NumberFormatException e) {
            response.setContentType("text/plain;charset=UTF-8");
            response.getWriter().println("Erreur de format : " + e.getMessage());
        } catch (Exception e) {
            response.setContentType("text/plain;charset=UTF-8");
            response.getWriter().println("--- ERREUR CRITIQUE DE BASE DE DONNEES ---");
            response.getWriter().println("Message: " + e.getMessage());
            if (e.getCause() != null) {
                response.getWriter().println("Cause: " + e.getCause().getMessage());
            }
            response.getWriter().println("\nStack Trace:");
            e.printStackTrace(response.getWriter());
        }
    }
}
