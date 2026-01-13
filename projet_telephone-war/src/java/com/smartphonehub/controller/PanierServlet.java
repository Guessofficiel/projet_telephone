package com.smartphonehub.controller;

import com.smartphonehub.dao.ArticleDAO;
import com.smartphonehub.dao.ArticleDAOImpl;
import com.smartphonehub.model.Article;
import com.smartphonehub.model.PanierItem;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/panier")
public class PanierServlet extends HttpServlet {
    private ArticleDAO articleDAO;

    @Override
    public void init() throws ServletException {
        articleDAO = new ArticleDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "voir";
        }

        HttpSession session = request.getSession();
        List<PanierItem> panier = (List<PanierItem>) session.getAttribute("panier");
        if (panier == null) {
            panier = new ArrayList<>();
            session.setAttribute("panier", panier);
        }

        if ("voir".equals(action)) {
            calculerTotal(request, panier);
            request.getRequestDispatcher("panier.jsp").forward(request, response);
        } else if ("supprimer".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            supprimerDuPanier(panier, id);
            response.sendRedirect("panier?action=voir");
        } else if ("ajouter".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            ajouterAuPanier(panier, id);
            // Redirect back to referring page or list
            String referer = request.getHeader("Referer");
            if (referer != null && !referer.endsWith("commande?action=acheter")) {
                response.sendRedirect(referer);
            } else {
                response.sendRedirect("articles?action=liste");
            }
        } else if ("vider".equals(action)) {
            panier.clear();
            response.sendRedirect("panier?action=voir");
        } else {
            response.sendRedirect("articles?action=liste");
        }
    }

    private void ajouterAuPanier(List<PanierItem> panier, int id) {
        // Check if exists
        for (PanierItem item : panier) {
            if (item.getArticle().getId() == id) {
                item.setQuantite(item.getQuantite() + 1);
                return;
            }
        }
        // If not exists, fetch and add
        Article article = articleDAO.trouverArticleParId(id);
        if (article != null) {
            panier.add(new PanierItem(article, 1));
        }
    }

    private void supprimerDuPanier(List<PanierItem> panier, int id) {
        panier.removeIf(item -> item.getArticle().getId() == id);
    }

    private void calculerTotal(HttpServletRequest request, List<PanierItem> panier) {
        double total = 0;
        for (PanierItem item : panier) {
            total += item.getTotalPrix();
        }
        request.setAttribute("totalPanier", total);
    }
}
