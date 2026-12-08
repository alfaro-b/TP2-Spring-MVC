package fr.fms.SpringStockMvc.web;

import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.service.ArticleService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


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

    /**
     * Supprime un article à partir de son identifiant et redirige vers la liste en conservant la pagination
     * et le mot-clé recherché.
     *
     * @param id identifiant de l'article à supprimer
     * @param page numéro de la page actuelle
     * @param keyword mot-clé utilisé pour la recherche
     * @param redirectAttributes attributs transmis lors de la redirection
     * @return redirection vers la liste des articles
     */
    @PostMapping("/delete")
    public String deleteArticle(
            @RequestParam("id") Long id,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name="keyword", defaultValue = "") String keyword,
            RedirectAttributes redirectAttributes
    ) {
        // Suppression de l'article depuis la couche service
        articleService.deleteArticle(id);
        // Conservation de la pagination et du mot-clé
        redirectAttributes.addAttribute("page", page);
        redirectAttributes.addAttribute("keyword", keyword);
        // Redirection vers la liste des articles actualisée
        return "redirect:/index";
    }

    /**
     * Affiche le formulaire de création d'un nouvel article.
     *
     * @param model modèle permettant de transmettre les données à la vue
     * @return nom de la vue contenant le formulaire
     */
    @GetMapping("/article")
    public String article(Model model) {
        // Création d'un article vide pour initialiser le formulaire
        model.addAttribute("article", new Article());
        return "article";
    }

    /**
     * Vérifie les données saisies dans le formulaire et enregistre
     * l'article si elles sont valides.
     *
     * @param article article contenant les données saisies par l'utilisateur
     * @param bindingResult résultat de la liaison et de la validation des données
     * @return formulaire en cas d'erreur ou redirection vers la liste des articles
     */
    @PostMapping("/save")
    public String saveArticle(@ModelAttribute("article") @Valid Article article, BindingResult bindingResult) {
        // Retour au formulaire si les données saisies sont invalides
        if(bindingResult.hasErrors()) {
            return "article";
        }
        // Enregistrement de l'article depuis la couche service
        articleService.saveArticle(article);
        // Redirection vers la liste des articles actualisée
        return "redirect:/index";
    }
}
