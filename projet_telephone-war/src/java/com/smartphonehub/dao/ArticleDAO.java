package com.smartphonehub.dao;

import com.smartphonehub.model.Article;
import java.util.List;

/**
 * Interface définissant les opérations CRUD pour les articles.
 */
public interface ArticleDAO {
    void ajouterArticle(Article article);

    List<Article> listerArticles();

    Article trouverArticleParId(int id);

    void modifierArticle(Article article);

    void supprimerArticle(int id);

    int compterArticles();

    int compterAccessoires();

    List<Article> listerArticles(int page, int size);

    int compterTousArticles();
}
