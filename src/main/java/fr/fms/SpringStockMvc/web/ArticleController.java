package fr.fms.SpringStockMvc.web;

import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.service.ArticleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;


/**
 * Contrôleur web permettant de gérer les requêtes HTTP liées aux articles.
 */
@Controller
public class ArticleController {

    // ==================== ATTRIBUTS ====================

    private final ArticleService articleService;

    // ==================== CONSTRUCTEUR ====================

    /**
     * Injection du service des articles par le constructeur.
     *
     * @param articleService service de gestion des articles
     */
    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

    // ==================== METHODES ====================

    /**
     * Récupère tous les articles et les transmet à la vue.
     *
     * @param model modèle permettant de transmettre les données à la vue
     * @return nom de la vue à afficher
     */
    @GetMapping("/index")
    public String index(Model model) {

        // Récupération des articles depuis la couche service
        List<Article> articles = articleService.getAllArticles();

        // Ajout de la liste des articles au modèle
        model.addAttribute("listArticle", articles);

        // Retour du nom de la vue Thymeleaf
        return "articles";
    }
}
