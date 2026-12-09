package fr.fms.SpringStockMvc.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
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

    @NotBlank(message = "Le nom est obligatoire.")
    @Size(min = 1, max = 100, message = "Le nom doit contenir entre 1 et 100 caractères.")
    private String name;

    @NotBlank(message = "La marque est obligatoire.")
    @Size(min = 1, max = 100, message = "Le marque doit contenir entre 1 et 100 caractères.")
    private String brand;

    @Positive(message = "Le prix doit être supérieur à 0.")
    private double price;
}
