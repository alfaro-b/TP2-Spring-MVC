package fr.fms.SpringStockMvc.service;

import fr.fms.SpringStockMvc.dao.ArticleRepository;
import fr.fms.SpringStockMvc.entities.Article;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service contenant les traitements métier liés aux articles.
 * Assure le lien entre le contrôleur et la couche d'accès aux données.
 */
@Service
public class ArticleService {

    // ==================== ATTRIBUTS ====================

    private final ArticleRepository articleRepository;

    // ================== CONSTRUCTEUR ==================

    /**
     * Injection du repository par le constructeur.
     *
     * @param articleRepository repository des articles
     */
    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    // ===================== MÉTHODES =====================

    /**
     * Récupère tous les articles enregistrés en base.
     *
     * @return liste de tous les articles
     */
    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }

    /**
     * Récupère les articles de manière paginée, triés par identifiant dans l'ordre croissant.
     *
     * @param page numéro de la page, à partir de 0
     * @param size nombre d'articles par page
     * @return page contenant les articles et les informations de pagination
     */
    public Page<Article> getArticlesByPage(int page, int size) {
        return articleRepository.findAll(PageRequest.of(page, size, Sort.by("id")));
    }

    /**
     * Recherche les articles par mot-clé et éventuellement par catégorie,
     * avec pagination et tri par identifiant dans l'ordre croissant.
     *
     * @param keyword mot-clé recherché dans le nom des articles
     * @param categoryId identifiant de la catégorie (null si aucun filtre)
     * @param page numéro de la page, à partir de 0
     * @param size nombre d'articles par page
     * @return page contenant les articles correspondant aux critères de recherche
     */
    public Page<Article> searchArticles(String keyword, Long categoryId, int page, int size) {

        // Définition des paramètres de pagination et de tri
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("id"));

        if (categoryId == null) {
            // Recherche sans filtre par catégorie
            return articleRepository.findByNameContains(keyword, pageRequest);
        } else {
            // Recherche limitée à la catégorie sélectionnée
            return articleRepository.findByNameContainsAndCategoryId(
                    keyword, categoryId, pageRequest);
        }
    }

    /**
     * Supprime un article de la base de données à partir de son identifiant.
     *
     * @param id identifiant de l'article à supprimer
     */
    public void deleteArticle(Long id) {
        articleRepository.deleteById(id);
    }

    /**
     * Enregistre un article en base de données.
     *
     * @param article article à enregistrer
     */
    public void saveArticle(Article article) {
        articleRepository.save(article);
    }

    /**
     * Recherche un article à partir de son identifiant.
     *
     * @param id identifiant de l'article
     * @return Optional contenant l'article si celui-ci existe
     */
    public Optional<Article> getArticleById(Long id) {
        return articleRepository.findById(id);
    }

}

