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

@WebServlet("/profil")
public class ProfilServlet extends HttpServlet {
    private UtilisateurDAO utilisateurDAO;

    @Override
    public void init() throws ServletException {
        utilisateurDAO = new UtilisateurDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("utilisateur") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // Refresh user data from DB to ensure form is up to date
        Utilisateur sessionUser = (Utilisateur) session.getAttribute("utilisateur");
        Utilisateur userFromDb = utilisateurDAO.trouverParNom(sessionUser.getNom());

        if (userFromDb != null) {
            request.setAttribute("user", userFromDb);
        } else {
            request.setAttribute("user", sessionUser);
        }

        request.getRequestDispatcher("profil.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("utilisateur") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        request.setCharacterEncoding("UTF-8");

        Utilisateur currentUser = (Utilisateur) session.getAttribute("utilisateur");

        // Get form data
        String nomComplet = request.getParameter("nomComplet");
        String email = request.getParameter("email");
        String telephone = request.getParameter("telephone");
        String adresse = request.getParameter("adresse");
        String password = request.getParameter("password");

        // Update object
        currentUser.setNomComplet(nomComplet);
        currentUser.setEmail(email);
        currentUser.setTelephone(telephone);
        currentUser.setAdresse(adresse);

        if (password != null && !password.trim().isEmpty()) {
            currentUser.setMotDePasse(password);
        }

        // Save to DB
        utilisateurDAO.mettreAJour(currentUser);

        // Update Session
        session.setAttribute("utilisateur", currentUser);

        // Redirect with success
        response.sendRedirect("profil?success=Profil mis a jour avec succes");
    }
}
