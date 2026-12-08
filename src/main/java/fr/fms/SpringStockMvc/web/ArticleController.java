package fr.fms.SpringStockMvc.web;

import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.service.ArticleService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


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
     * Récupère une page d'articles et transmet les données à la vue.
     *
     * @param model modèle permettant de transmettre les données à la vue
     * @param page numéro de la page demandée, à partir de 0
     * @return nom de la vue à afficher
     */
    @GetMapping("/index")
    public String index(Model model, @RequestParam(name="page", defaultValue = "0")int page) {

        // Récupération de 5 articles par page depuis la couche service
        Page<Article> articles = articleService.getArticlesByPage(page, 5);

        // Transmission de la page d'articles au modèle
        model.addAttribute("listArticle", articles);

        // Retour du nom de la vue Thymeleaf
        return "articles";
    }
}
