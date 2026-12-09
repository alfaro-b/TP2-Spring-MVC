package fr.fms.SpringStockMvc.dao;

import fr.fms.SpringStockMvc.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Interface permettant l'accès aux données des catégories.
 * Hérite des méthodes de JpaRepository pour effectuer les opérations CRUD sur les catégories en base de données.
 */
public interface CategoryRepository extends JpaRepository<Category, Long> {

}
