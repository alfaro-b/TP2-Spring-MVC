package fr.fms.SpringStockMvc.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;


/**
 * Entité représentant un article.
 */
@Entity // Déclare une entité JPA
@Data // Génère les accesseurs, toString, equals et hashCode
@AllArgsConstructor // Génère un constructeur avec tous les attributs
@NoArgsConstructor // Génère un constructeur vide nécessaire à JPA
public class Article {

    // ==================== ATTRIBUTS ====================

    // Clé primaire générée automatiquement par la base de données
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String brand;
    private double price;
}
