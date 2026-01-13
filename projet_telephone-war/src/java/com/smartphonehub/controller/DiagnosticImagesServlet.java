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

@WebServlet("/diagnostic-images")
public class DiagnosticImagesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        ArticleDAO articleDAO = new ArticleDAOImpl();
        List<Article> articles = articleDAO.listerArticles();

        out.println("<html><head><style>");
        out.println("table { border-collapse: collapse; width: 100%; }");
        out.println("th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }");
        out.println("th { background-color: #4CAF50; color: white; }");
        out.println("</style></head><body>");
        out.println("<h2>Diagnostic des URLs d'images</h2>");
        out.println("<p>Context Path: <strong>" + request.getContextPath() + "</strong></p>");

        out.println("<table>");
        out.println("<tr><th>ID</th><th>Nom</th><th>Image URL (DB)</th><th>Test Image</th></tr>");

        for (Article article : articles) {
            String imageUrl = article.getImageUrl();
            out.println("<tr>");
            out.println("<td>" + article.getId() + "</td>");
            out.println("<td>" + article.getNom() + "</td>");
            out.println("<td>" + (imageUrl != null ? imageUrl : "NULL") + "</td>");
            out.println("<td><img src='" + (imageUrl != null ? imageUrl : "")
                    + "' style='max-width:100px; max-height:100px;' onerror='this.alt=\"ERREUR\"'></td>");
            out.println("</tr>");
        }

        out.println("</table>");
        out.println("<hr>");
        out.println("<h3>Test des chemins possibles:</h3>");
        out.println("<p>Image avec chemin relatif: <img src='images/default.png' style='max-width:100px;'></p>");
        out.println("<p>Image avec context path: <img src='" + request.getContextPath()
                + "/images/default.png' style='max-width:100px;'></p>");
        out.println("</body></html>");
    }
}
