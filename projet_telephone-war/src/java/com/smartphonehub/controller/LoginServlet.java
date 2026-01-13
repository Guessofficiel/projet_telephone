package com.smartphonehub.controller;

import com.smartphonehub.dao.UtilisateurDAO;
import com.smartphonehub.dao.UtilisateurDAOImpl;
import com.smartphonehub.model.Utilisateur;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Servlet gérant la connexion et la déconnexion des utilisateurs.
 */
@WebServlet(name = "LoginServlet", urlPatterns = { "/login", "/logout" })
public class LoginServlet extends HttpServlet {
    private UtilisateurDAO utilisateurDAO;

    @Override
    public void init() throws ServletException {
        utilisateurDAO = new UtilisateurDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();
        if ("/logout".equals(path)) {
            HttpSession session = request.getSession(false);
            if (session != null) {
                session.invalidate();
            }
            response.sendRedirect("login.jsp");
        } else {
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String nom = request.getParameter("nom");
        String password = request.getParameter("password");

        // Hardcoded default admin check
        if ("admin".equals(nom) && "admin123".equals(password)) {
            Utilisateur adminUser = new Utilisateur();
            adminUser.setId(0); // ID 0 or -1 for system admin
            adminUser.setNom("admin");
            adminUser.setNomComplet("Administrateur Système");
            adminUser.setRole("ADMIN");

            HttpSession session = request.getSession();
            session.setAttribute("utilisateur", adminUser);
            response.sendRedirect("dashboard");
            return;
        }

        Utilisateur user = utilisateurDAO.authentifier(nom, password);

        if (user != null) {
            utilisateurDAO.mettreAJourDerniereConnexion(user.getId());
            HttpSession session = request.getSession();
            session.setAttribute("utilisateur", user);
            response.sendRedirect("dashboard");
        } else {
            request.setAttribute("erreur", "Nom d'utilisateur ou mot de passe incorrect.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}
