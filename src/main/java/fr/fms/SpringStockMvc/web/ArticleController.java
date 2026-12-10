package fr.fms.SpringStockMvc.web;

import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.service.ArticleService;
import fr.fms.SpringStockMvc.service.CategoryService;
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

import java.util.Optional;


/**
 * Contrôleur web permettant de gérer les requêtes HTTP liées aux articles.
 */
@Controller
public class ArticleController {

    // ==================== ATTRIBUTS ====================

    private final ArticleService articleService;
    private final CategoryService categoryService;

    // ==================== CONSTRUCTEUR ====================

    /**
     * Injection des services des articles et des catégories par le constructeur.
     *
     * @param articleService service de gestion des articles
     * @param categoryService service de gestion des catégories
     */
    public ArticleController(ArticleService articleService, CategoryService categoryService) {
        this.articleService = articleService;
        this.categoryService = categoryService;
    }

    // ==================== METHODES ====================

    /**
     * Recherche les articles par mot-clé et éventuellement par catégorie,
     * puis transmet les résultats paginés et les catégories à la vue.
     *
     * @param model modèle permettant de transmettre les données à la vue
     * @param page numéro de la page demandée, à partir de 0
     * @param keyword mot-clé recherché dans le nom des articles
     * @param categoryId identifiant de la catégorie (null si aucun filtre)
     * @return nom de la vue à afficher
     */
    @GetMapping("/index")
    public String index(Model model,
                        @RequestParam(name="page", defaultValue = "0") int page,
                        @RequestParam(name="keyword", defaultValue = "") String keyword,
                        @RequestParam(name = "categoryId", required = false) Long categoryId) {

        // Recherche des articles avec pagination et filtrage
        Page<Article> articles = articleService.searchArticles(keyword, categoryId, page, 5);

        // Transmission des résultats de la recherche à la vue
        model.addAttribute("listArticle", articles);

        // Conservation du mot-clé utilisé pour la recherche
        model.addAttribute("keyword", keyword);

        // Transmission de la liste des catégories à la vue
        model.addAttribute("listCategory", categoryService.getAllCategories());

        // Conservation de la catégorie sélectionnée
        model.addAttribute("categoryId", categoryId);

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
     * @param categoryId identifiant de la catégorie (null si aucun filtre)
     * @param redirectAttributes attributs transmis lors de la redirection
     * @return redirection vers la liste des articles
     */
    @PostMapping("/delete")
    public String deleteArticle(
            @RequestParam("id") Long id,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name="keyword", defaultValue = "") String keyword,
            @RequestParam(name = "categoryId", required = false) Long categoryId,
            RedirectAttributes redirectAttributes
    ) {
        // Suppression de l'article depuis la couche service
        articleService.deleteArticle(id);
        // Conservation de la pagination, du mot-clé et de la catégorie
        redirectAttributes.addAttribute("page", page);
        redirectAttributes.addAttribute("keyword", keyword);
        redirectAttributes.addAttribute("categoryId", categoryId);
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
            if (article.getId() == null) {
                return "article";
            } else {
                return "articleDetail";
            }
        }
        // Enregistrement de l'article depuis la couche service
        articleService.saveArticle(article);
        // Redirection vers la liste des articles actualisée
        return "redirect:/index";
    }

    /**
     * Recherche un article à partir de son identifiant et affiche le formulaire permettant de le modifier.
     *
     * @param id identifiant de l'article
     * @param model modèle permettant de transmettre les données à la vue
     * @return nom de la vue contenant le formulaire de modification
     */
    @GetMapping("/articledetail")
    public String articleDetail(@RequestParam("id") Long id, Model model) {

        // Recherche de l'article
        Article article = articleService.getArticleById(id).orElseThrow();

        // Transmission de l'article à la vue
        model.addAttribute("article", article);

        return "articleDetail";
    }

}
