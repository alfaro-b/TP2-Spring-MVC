package fr.fms.SpringStockMvc.web;

import fr.fms.SpringStockMvc.entities.Cart;
import fr.fms.SpringStockMvc.service.ArticleService;
import jakarta.servlet.http.HttpSession;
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
}
