/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cycletrack.controller;

import com.mycompany.cycletrack.dao.ArticleDAO;
import com.mycompany.cycletrack.model.Article;
import java.util.List;
/**
 *
 * @author user
 */
    
public class ArticleController {
    private ArticleDAO articleDAO;

    public ArticleController() {
        this.articleDAO = new ArticleDAO();
    }

    public List<Article> getAllArticles() {
        return articleDAO.findAll();
    }

    public String createArticle(int userId, String title, String content) {
        System.out.println("DEBUG: ArticleController.createArticle called");
        if (title.isEmpty() || content.isEmpty()) {
            System.out.println("DEBUG: ArticleController validation failed");
            return "Judul dan isi tidak boleh kosong.";
        }

        Article article = new Article();
        article.setUserId(userId);
        article.setTitle(title);
        article.setContent(content);

        if (articleDAO.save(article)) {
            System.out.println("DEBUG: ArticleController createArticle SUCCESS");
            return "SUCCESS";
        }
        System.out.println("DEBUG: ArticleController createArticle FAILED");
        return "Gagal membuat artikel.";
    }

    public String updateArticle(int articleId, int userId, String title, String content) {
        if (title.isEmpty() || content.isEmpty()) return "Judul dan isi tidak boleh kosong.";

        Article article = articleDAO.findById(articleId);
        if (article == null) return "Artikel tidak ditemukan.";
        if (article.getUserId() != userId) return "Anda tidak memiliki akses untuk mengedit artikel ini.";

        article.setTitle(title);
        article.setContent(content);

        if (articleDAO.update(article)) return "SUCCESS";
        return "Gagal memperbarui artikel.";
    }

    public String deleteArticle(int articleId, int userId) {
        Article article = articleDAO.findById(articleId);
        if (article == null) return "Artikel tidak ditemukan.";
        if (article.getUserId() != userId) return "Anda tidak memiliki akses untuk menghapus artikel ini.";

        if (articleDAO.delete(articleId)) return "SUCCESS";
        return "Gagal menghapus artikel.";
    }

    public Article getArticleById(int id) {
        return articleDAO.findById(id);
    }
}

