package fr.fms.SpringStockMvc.dao;

import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.entities.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;


/**
 * Interface permettant l'accès aux données des articles.
 * Hérite des méthodes de JpaRepository pour effectuer les opérations CRUD sur les articles en base de données.
 */
public interface ArticleRepository extends JpaRepository<Article, Long> {

    /**
     * Recherche les articles dont le nom contient le mot-clé.
     *
     * @param keyword mot-clé recherché dans le nom des articles
     * @param pageable paramètres de pagination et de tri
     * @return page contenant les articles correspondant à la recherche
     */
    Page<Article> findByNameContains(String keyword, Pageable pageable);

    /**
     * Recherche les articles dont le nom contient le mot-clé et appartenant à la catégorie sélectionnée.
     *
     * @param keyword mot-clé recherché dans le nom des articles
     * @param categoryId identifiant de la catégorie
     * @param pageable paramètres de pagination et de tri
     * @return page contenant les articles correspondant aux critères
     */
    Page<Article> findByNameContainsAndCategoryId(String keyword, Long categoryId, Pageable pageable);


}
