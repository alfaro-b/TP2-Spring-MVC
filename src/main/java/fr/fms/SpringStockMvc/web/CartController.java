package fr.fms.SpringStockMvc.web;

import org.springframework.ui.Model;
import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.entities.Cart;
import fr.fms.SpringStockMvc.service.ArticleService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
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

    /**
     * Affiche le contenu du panier associé à la session.
     *
     * @param model modèle permettant de transmettre les données à la vue
     * @param session session HTTP de l'utilisateur
     * @return nom de la vue contenant le panier
     */
    @GetMapping("/cart")
    public String displayCart(Model model, HttpSession session) {

        // Récupère ou initialise le panier de la session
        Cart cart = getCart(session);

        // Transmet le panier à la vue Thymeleaf
        model.addAttribute("cart", cart);

        // Retourne le nom de la vue Thymeleaf
        return "cart";
    }

    /**
     * Augmente d'une unité la quantité d'un article dans le panier.
     *
     * @param id identifiant de l'article
     * @param session session HTTP de l'utilisateur
     * @return redirection vers le panier
     */
    @PostMapping("/cart/increase")
    public String increaseQuantity(@RequestParam("id") Long id,
                                   HttpSession session) {

        Optional<Article> article = articleService.getArticleById(id);

        if (article.isPresent()) {
            Cart cart = getCart(session);
            cart.addArticle(article.get());
        }

        return "redirect:/cart";
    }

    /**
     * Diminue d'une unité la quantité d'un article dans le panier.
     *
     * @param id identifiant de l'article
     * @param session session HTTP de l'utilisateur
     * @return redirection vers le panier
     */
    @PostMapping("/cart/decrease")
    public String decreaseQuantity(@RequestParam("id") Long id, HttpSession session) {

        Cart cart = getCart(session);
        cart.decreaseArticleQuantity(id);

        return "redirect:/cart";
    }

    /**
     * Supprime entièrement une ligne du panier.
     *
     * @param id identifiant de l'article à supprimer
     * @param session session HTTP de l'utilisateur
     * @return redirection vers le panier
     */
    @PostMapping("/cart/remove")
    public String removeArticleFromCart(@RequestParam("id") Long id,
                                        HttpSession session) {

        // Récupère le panier de la session
        Cart cart = getCart(session);

        // Supprime la ligne correspondant à l'article
        cart.removeArticle(id);

        return "redirect:/cart";
    }

}
