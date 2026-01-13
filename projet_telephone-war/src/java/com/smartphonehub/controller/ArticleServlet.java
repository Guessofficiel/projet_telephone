package com.smartphonehub.controller;

import com.smartphonehub.dao.ArticleDAO;
import com.smartphonehub.dao.ArticleDAOImpl;
import com.smartphonehub.model.Article;
import com.smartphonehub.model.Telephone;
import com.smartphonehub.model.Utilisateur;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;

/**
 * Servlet gérant le CRUD des articles et téléphones.
 */
@WebServlet("/articles")
@MultipartConfig(fileSizeThreshold = 1024 * 1024, maxFileSize = 1024 * 1024 * 5, maxRequestSize = 1024 * 1024 * 5 * 5)
public class ArticleServlet extends HttpServlet {
    private ArticleDAO articleDAO;
    private static final String UPLOAD_DIR = "images";

    @Override
    public void init() throws ServletException {
        articleDAO = new ArticleDAOImpl();
    }

    private void afficherDetails(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idStr = request.getParameter("id");
        System.out.println("DEBUG: afficherDetails called for ID: " + idStr);
        if (idStr != null && !idStr.isEmpty()) {
            try {
                int id = Integer.parseInt(idStr);
                Article article = articleDAO.trouverArticleParId(id);
                System.out.println("DEBUG: Article found: " + (article != null ? article.getNom() : "null"));
                if (article != null) {
                    request.setAttribute("article", article);
                    request.getRequestDispatcher("detailsArticle.jsp").forward(request, response);
                    return;
                }
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
        System.out.println("DEBUG: Article not found or invalid ID. Redirecting to list.");
        response.sendRedirect("articles?action=liste&error=Article introuvable");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        System.out.println("DEBUG: ArticleServlet doGet called. Action: " + action);
        if (action == null)
            action = "liste";

        HttpSession session = request.getSession();
        Utilisateur user = (Utilisateur) session.getAttribute("utilisateur");

        try {
            if (action.equals("liste")) {
                System.out.println("DEBUG: Lister articles...");

                int page = 1;
                int size = 9; // Articles per page

                if (request.getParameter("page") != null) {
                    try {
                        page = Integer.parseInt(request.getParameter("page"));
                    } catch (NumberFormatException e) {
                        page = 1;
                    }
                }

                List<Article> articles = articleDAO.listerArticles(page, size);
                int totalArticles = articleDAO.compterTousArticles();
                int totalPages = (int) Math.ceil((double) totalArticles / size);

                System.out.println("DEBUG: Page: " + page + ", Articles trouvés: "
                        + (articles != null ? articles.size() : "null"));

                request.setAttribute("articles", articles);
                request.setAttribute("currentPage", page);
                request.setAttribute("totalPages", totalPages);

                request.getRequestDispatcher("listeArticles.jsp").forward(request, response);
            } else if (action.equals("ajouter")) {
                if (user == null || !"ADMIN".equals(user.getRole())) {
                    response.sendRedirect("articles?action=liste&error=Acces refuse");
                    return;
                }
                request.getRequestDispatcher("ajouterArticle.jsp").forward(request, response);
            } else if (action.equals("modifier")) {
                if (user == null || !"ADMIN".equals(user.getRole())) {
                    response.sendRedirect("articles?action=liste&error=Acces refuse");
                    return;
                }
                int id = Integer.parseInt(request.getParameter("id"));
                Article article = articleDAO.trouverArticleParId(id);
                request.setAttribute("article", article);
                request.getRequestDispatcher("ajouterArticle.jsp").forward(request, response);
            } else if (action.equals("supprimer")) {
                if (user == null || !"ADMIN".equals(user.getRole())) {
                    response.sendRedirect("articles?action=liste&error=Acces refuse");
                    return;
                }
                int id = Integer.parseInt(request.getParameter("id"));
                articleDAO.supprimerArticle(id);
                response.sendRedirect("articles?action=liste");
            } else if (action.equals("details")) {
                afficherDetails(request, response);
            } else {
                response.sendRedirect("articles?action=liste");
            }
        } catch (Exception e) {
            System.err.println("DEBUG ERROR in ArticleServlet: " + e.getMessage());
            e.printStackTrace();
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Utilisateur user = (Utilisateur) session.getAttribute("utilisateur");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            response.sendRedirect("articles?action=liste&error=Acces refuse");
            return;
        }

        request.setCharacterEncoding("UTF-8");
        try {
            String type = request.getParameter("type");
            String nom = request.getParameter("nom");
            String description = request.getParameter("description");

            String prixStr = request.getParameter("prix");
            double prix = (prixStr != null && !prixStr.isEmpty()) ? Double.parseDouble(prixStr) : 0.0;

            String quantiteStr = request.getParameter("quantite");
            int quantite = (quantiteStr != null && !quantiteStr.isEmpty()) ? Integer.parseInt(quantiteStr) : 0;

            // Gérer l'upload d'image
            String imageUrl = "";
            try {
                Part filePart = request.getPart("image");
                String fileName = (filePart != null) ? filePart.getSubmittedFileName() : null;

                if (fileName != null && !fileName.trim().isEmpty()) {
                    String nameOnly = Paths.get(fileName).getFileName().toString();

                    // Résolution robuste du chemin
                    String uploadPath = getServletContext().getRealPath("/" + UPLOAD_DIR);
                    if (uploadPath == null) {
                        // Fallback si getRealPath("/images") est null
                        String root = getServletContext().getRealPath("/");
                        if (root == null)
                            root = getServletContext().getRealPath("");
                        uploadPath = root + File.separator + UPLOAD_DIR;
                    }

                    File uploadDir = new File(uploadPath);
                    if (!uploadDir.exists()) {
                        uploadDir.mkdirs();
                    }

                    File fileToSave = new File(uploadDir, nameOnly);
                    System.err.println("DEBUG FINAL ATTEMPT - Writing to: " + fileToSave.getAbsolutePath());

                    // Utiliser java.nio.file.Files.copy au lieu de part.write() car c'est plus
                    // stable sur Windows
                    java.nio.file.Files.copy(filePart.getInputStream(), fileToSave.toPath(),
                            java.nio.file.StandardCopyOption.REPLACE_EXISTING);

                    System.err.println("DEBUG SUCCESS: Image saved successfully.");
                    imageUrl = UPLOAD_DIR + "/" + nameOnly;
                } else {
                    String current = request.getParameter("currentImageUrl");
                    imageUrl = (current != null && !current.trim().isEmpty()) ? current : "";
                }
            } catch (Exception e) {
                System.err.println("DEBUG ERROR in upload: " + e.getMessage());
                e.printStackTrace();
                String current = request.getParameter("currentImageUrl");
                imageUrl = (current != null) ? current : "";
            }
            if (imageUrl == null || imageUrl.equals("null"))
                imageUrl = "";

            Article article;
            if ("TELEPHONE".equals(type)) {
                String marque = request.getParameter("marque");
                String modele = request.getParameter("modele");
                String ram = request.getParameter("ram");
                String stockage = request.getParameter("stockage");
                article = new Telephone(0, nom, description, prix, quantite, imageUrl, marque, modele, ram, stockage);
            } else {
                article = new Article(0, nom, description, prix, quantite, imageUrl, type);
            }

            String idStr = request.getParameter("id");
            if (idStr != null && !idStr.isEmpty()) {
                article.setId(Integer.parseInt(idStr));
                articleDAO.modifierArticle(article);
            } else {
                articleDAO.ajouterArticle(article);
            }

            response.sendRedirect("articles?action=liste");
        } catch (NumberFormatException e) {
            request.setAttribute("error",
                    "Veuillez entrer des valeurs numériques valides pour le prix et la quantité.");
            request.getRequestDispatcher("ajouterArticle.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException(e);
        }
    }
}
