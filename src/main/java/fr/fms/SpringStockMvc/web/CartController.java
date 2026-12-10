package fr.fms.SpringStockMvc.web;

import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.entities.Cart;
import fr.fms.SpringStockMvc.service.ArticleService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;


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

    /**
     * Récupère le panier enregistré dans la session HTTP.
     * Si aucun panier n'existe, crée un nouveau panier et le conserve dans la session.
     *
     * @param session session HTTP de l'utilisateur
     * @return panier associé à la session
     */
    private Cart getCart(HttpSession session) {

        // Récupère le panier stocké dans la session.
        // getAttribute() retourne un Object : un cast en Cart est nécessaire.
        Cart cart = (Cart) session.getAttribute("cart");

        // Vérifie si aucun panier n'est encore associé à la session
        if (cart == null) {

            // Initialise un nouveau panier vide
            cart = new Cart();

            // Stocke le panier dans la session pour le conserver entre les différentes requêtes HTTP
            session.setAttribute("cart", cart);
        }

        // Retourne le panier existant ou nouvellement créé
        return cart;
    }

    /**
     * Ajoute un article au panier associé à la session.
     * Si l'article est déjà présent, augmente sa quantité d'une unité.
     *
     * @param id identifiant de l'article à ajouter
     * @param session session HTTP de l'utilisateur
     * @return redirection vers la liste des articles
     */
    @PostMapping("/cart/add")
    public String addArticleToCart(@RequestParam("id") Long id,
                                   HttpSession session) {

        // Recherche de l'article en base de données
        Optional<Article> article = articleService.getArticleById(id);

        // Vérifie que l'article existe
        if (article.isPresent()) {

            // Récupère ou initialise le panier de la session
            Cart cart = getCart(session);

            // Extrait l'article de l'Optional et l'ajoute au panier
            cart.addArticle(article.get());
        }

        // Redirige vers la liste des articles
        return "redirect:/index";
    }

}
