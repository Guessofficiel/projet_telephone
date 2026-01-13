package com.smartphonehub.controller;

import com.smartphonehub.dao.ArticleDAO;
import com.smartphonehub.dao.ArticleDAOImpl;
import com.smartphonehub.model.Article;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/fix-images")
public class FixImagesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        ArticleDAO articleDAO = new ArticleDAOImpl();
        List<Article> articles = articleDAO.listerArticles();

        out.println("<html><body>");
        out.println("<h2>Correction des URLs d'images</h2>");

        int updated = 0;
        for (Article article : articles) {
            String oldUrl = article.getImageUrl();
            String newUrl = "images/default.png"; // Cette image existe dans votre projet

            // Mettre à jour tous les articles pour utiliser l'image par défaut
            article.setImageUrl(newUrl);
            articleDAO.modifierArticle(article);
            out.println("<p>✓ Article #" + article.getId() + " (" + article.getNom() + "): <br>");
            out.println("   Ancien: " + (oldUrl != null ? oldUrl : "NULL") + "<br>");
            out.println("   Nouveau: " + newUrl + "</p>");
            updated++;
        }

        out.println("<hr>");
        out.println("<p><strong>✅ " + updated + " articles mis à jour avec succès!</strong></p>");
        out.println(
                "<p><a href='articles?action=liste' style='background: #4CAF50; color: white; padding: 10px 20px; text-decoration: none; border-radius: 5px;'>Retour à la liste des articles</a></p>");
        out.println("</body></html>");
    }
}
