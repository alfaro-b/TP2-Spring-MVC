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
     * Recherche les articles par mot-clé et transmet les résultats paginés à la vue.
     *
     * @param model modèle permettant de transmettre les données à la vue
     * @param page numéro de la page demandée, à partir de 0
     * @param keyword mot-clé recherché dans le nom des articles
     * @return nom de la vue à afficher
     */
    @GetMapping("/index")
    public String index(Model model,
                        @RequestParam(name="page", defaultValue = "0") int page,
                        @RequestParam(name="keyword", defaultValue = "") String keyword) {

        // Recherche des articles avec pagination
        Page<Article> articles = articleService.searchArticles(keyword, page, 5);

        // Transmission des résultats de la recherche à la vue
        model.addAttribute("listArticle", articles);

        // Conservation du mot-clé utilisé pour la recherche
        model.addAttribute("keyword", keyword);

        // Retour du nom de la vue Thymeleaf
        return "articles";
    }
}
