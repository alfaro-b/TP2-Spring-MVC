package fr.fms.SpringStockMvc.web;

import fr.fms.SpringStockMvc.service.ArticleService;
import org.springframework.stereotype.Controller;


@Controller
public class CartController {

    // ==================== ATTRIBUTS ====================

    private final ArticleService articleService;


    // ==================== CONSTRUCTEUR ====================

    /**
     * Injection du service des articles par le constructeur.
     *
     * @param articleService service de gestion des articles
     */
    public CartController(ArticleService articleService) {
        this.articleService = articleService;
    }

    // ==================== METHODES ====================
}
