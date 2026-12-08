package fr.fms.SpringStockMvc.dao;

import fr.fms.SpringStockMvc.entities.Article;
import org.springframework.data.jpa.repository.JpaRepository;


/**
 * Interface permettant l'accès aux données des articles.
 * Hérite des méthodes de JpaRepository pour effectuer les opérations CRUD sur les articles en base de données.
 */
public interface ArticleRepository extends JpaRepository<Article, Long> {
}
