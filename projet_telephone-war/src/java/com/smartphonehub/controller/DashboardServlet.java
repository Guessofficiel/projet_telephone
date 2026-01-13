package com.smartphonehub.controller;

import com.smartphonehub.dao.ArticleDAO;
import com.smartphonehub.dao.ArticleDAOImpl;
import com.smartphonehub.dao.CommandeDAO;
import com.smartphonehub.dao.CommandeDAOImpl;
import com.smartphonehub.model.Utilisateur;
import com.smartphonehub.model.Commande;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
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
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("utilisateur") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        Utilisateur user = (Utilisateur) session.getAttribute("utilisateur");

        try {
            if ("ADMIN".equals(user.getRole())) {
                int nbTelephones = articleDAO.compterArticles();
                int nbAccessoires = articleDAO.compterAccessoires();
                int nbCommandes = commandeDAO.compterTotalCommandes();

                request.setAttribute("nbTelephones", nbTelephones);
                request.setAttribute("nbAccessoires", nbAccessoires);
                request.setAttribute("nbCommandes", nbCommandes);
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
            } else {
                List<Commande> mesCommandes = commandeDAO.listerCommandesParUtilisateur(user.getId());

                // Calcul des statistiques client
                int clientNbCommandes = mesCommandes.size();
                double clientTotalDepense = 0.0;
                for (Commande c : mesCommandes) {
                    clientTotalDepense += c.getMontantPaye();
                }

                request.setAttribute("commandes", mesCommandes);
                request.setAttribute("clientNbCommandes", clientNbCommandes);
                request.setAttribute("clientTotalDepense", String.format("%.2f", clientTotalDepense));

                request.getRequestDispatcher("client_dashboard.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
