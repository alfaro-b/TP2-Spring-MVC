package fr.fms.SpringStockMvc.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe représentant un panier non persisté en BDD.
 * Contient la liste des articles sélectionnés avec leurs quantités.
 */
@Data // Génère les accesseurs, toString, equals et hashCode
@AllArgsConstructor // Génère un constructeur avec tous les attributs
@NoArgsConstructor // Génère un constructeur vide
public class Cart {

    // ==================== ATTRIBUTS ====================

    private List<CartItem> cartItemList = new ArrayList<>();

    // ===================== MÉTHODES =====================

    /**
     * Calcule le montant total du panier.
     *
     * @return somme des sous-totaux des lignes du panier
     */
    public double getTotal() {
        double total = 0;
        for (CartItem cartItem : cartItemList) {
            total += cartItem.getSubTotal();
        }
        return total;
    }

    /**
     * Ajoute un article au panier.
     * Si l'article est déjà présent, augmente sa quantité.
     * Sinon, crée une nouvelle ligne dans le panier.
     *
     * @param article article à ajouter au panier
     */
    public void addArticle(Article article) {

        for (CartItem cartItem : cartItemList) {
            if (cartItem.getArticle().getId().equals(article.getId())) {
                cartItem.addQuantity();
                return;
            }
        }

        cartItemList.add(new CartItem(article, 1));
    }

    /**
     * Supprime entièrement une ligne du panier.
     *
     * @param articleId identifiant de l'article à supprimer
     */
    public void removeArticle(Long articleId) {
        cartItemList.removeIf(
                cartItem -> cartItem.getArticle().getId().equals(articleId)
        );
    }

    /**
     * Diminue d'une unité la quantité d'un article dans le panier.
     * Supprime la ligne si la quantité atteint zéro.
     *
     * @param articleId identifiant de l'article concerné
     */
    public void decreaseArticleQuantity(Long articleId) {
        for (CartItem cartItem : cartItemList) {
            if (cartItem.getArticle().getId().equals(articleId)) {
                cartItem.removeQuantity();

                if (cartItem.getQuantity() == 0) {
                    removeArticle(articleId);
                }

                return;
            }
        }
    }

    /**
     * Vide entièrement le panier en supprimant toutes ses lignes.
     */
    public void clear() {
        cartItemList.clear();
    }

}