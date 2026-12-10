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
     * @param quantity quantité supplémentaire à ajouter
     * @throws IllegalArgumentException si la quantité est négative ou nulle
     */
    public void addArticle(Article article, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "La quantité doit être strictement positive.");
        }

        for (CartItem cartItem : cartItemList) {
            if (cartItem.getArticle().getId().equals(article.getId())) {
                cartItem.addQuantity(quantity);
                return;
            }
        }

        cartItemList.add(new CartItem(article, quantity));
    }

}