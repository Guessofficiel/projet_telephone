package com.smartphonehub.controller;

import com.smartphonehub.dao.UtilisateurDAO;
import com.smartphonehub.dao.UtilisateurDAOImpl;
import com.smartphonehub.model.Utilisateur;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet pour gérer l'inscription des utilisateurs.
 */
@WebServlet(name = "RegisterServlet", urlPatterns = { "/RegisterServlet" })
public class RegisterServlet extends HttpServlet {

    private UtilisateurDAO utilisateurDAO;

    @Override
    public void init() throws ServletException {
        utilisateurDAO = new UtilisateurDAOImpl();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String nomFamille = request.getParameter("nomFamille");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        if (!password.equals(confirmPassword)) {
            request.setAttribute("error", "Les mots de passe ne correspondent pas.");
            request.getRequestDispatcher("inscription.jsp").forward(request, response);
            return;
        }

        String role = "CLIENT";

        // Vérification de l'existence (unicité)
        if (utilisateurDAO.existeParNom(nom)) {
            request.setAttribute("error", "Ce nom d'utilisateur est déjà pris.");
            request.getRequestDispatcher("inscription.jsp").forward(request, response);
            return;
        }
        if (utilisateurDAO.existeParMotDePasse(password)) {
            request.setAttribute("error", "Ce mot de passe est déjà utilisé par un autre utilisateur.");
            request.getRequestDispatcher("inscription.jsp").forward(request, response);
            return;
        }

        String nomComplet = prenom + " " + nomFamille;

        // Créer l'utilisateur avec le rôle ADMIN et champs simplifiés
        Utilisateur user = new Utilisateur(0, nom, null, password, role, nomComplet, null, null, null, null,
                true);

        try {
            int userId = utilisateurDAO.inscrire(user);
            if (userId > 0) {
                user.setId(userId);
                // Auto-connexion : initialisation de la session
                jakarta.servlet.http.HttpSession session = request.getSession();
                session.setAttribute("utilisateur", user);
                // Redirection vers le tableau de bord
                response.sendRedirect("dashboard");
            } else {
                request.setAttribute("error", "Erreur technique lors de la création du compte.");
                request.getRequestDispatcher("inscription.jsp").forward(request, response);
            }
        } catch (Exception e) {
            response.setContentType("text/plain;charset=UTF-8");
            response.getWriter().println("--- ERREUR CRITIQUE INSCRIPTION ---");
            response.getWriter().println("Message: " + e.getMessage());
            e.printStackTrace(response.getWriter());
            return;
        }
    }
}
