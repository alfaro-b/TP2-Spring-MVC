package fr.fms.SpringStockMvc.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * Classe représentant une ligne du panier non persistée en BDD.
 * Contient un article et la quantité sélectionnée.
 */
@Data // Génère les accesseurs, toString, equals et hashCode
@AllArgsConstructor // Génère un constructeur avec tous les attributs
@NoArgsConstructor // Génère un constructeur vide
public class CartItem {

    // ==================== ATTRIBUTS ====================

    private Article article;

    private int quantity;


    // ===================== MÉTHODES =====================


    /**
     * Calcule le sous-total de la ligne du panier.
     *
     * @return prix unitaire de l'article multiplié par sa quantité
     */
    public double getSubTotal() {
        return article.getPrice() * quantity;
    }

    /**
     * Augmente d'une unité la quantité de l'article.
     */
    public void addQuantity() {
        this.quantity++;
    }

    /**
     * Diminue d'une unité la quantité de l'article.
     */
    public void removeQuantity() {
        if (quantity>=1) {
            this.quantity--;
        }
    }

}
