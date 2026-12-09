package fr.fms.SpringStockMvc.service;

import fr.fms.SpringStockMvc.dao.CategoryRepository;
import fr.fms.SpringStockMvc.entities.Category;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service contenant les traitements métier liés aux catégories.
 * Assure le lien entre le contrôleur et la couche d'accès aux données.
 */
@Service
public class CategoryService {

    // ==================== ATTRIBUTS ====================

    private final CategoryRepository categoryRepository;

    // ================== CONSTRUCTEUR ==================

    /**
     * Injection du repository par le constructeur.
     *
     * @param categoryRepository repository des catégories
     */
    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    // ===================== MÉTHODES =====================

    /**
     * Récupère toutes les catégories enregistrées en base.
     *
     * @return liste de toutes les catégories
     */
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

}
