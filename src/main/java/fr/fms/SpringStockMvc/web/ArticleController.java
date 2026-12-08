package fr.fms.SpringStockMvc.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


/**
 * Contrôleur web permettant de gérer les requêtes HTTP liées aux articles.
 */
@Controller
public class ArticleController {

    /**
     * Affiche la page des articles.
     *
     * @return nom de la vue à afficher
     */
    @GetMapping("/index")
    public String index() {
        return "articles";
    }
}
