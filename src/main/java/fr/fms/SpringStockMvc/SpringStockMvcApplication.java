package fr.fms.SpringStockMvc;

import fr.fms.SpringStockMvc.dao.ArticleRepository;
import fr.fms.SpringStockMvc.dao.CategoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principale de l'application de gestion de stock.
 * Permet de démarrer Spring Boot et d'exécuter des jeux d'essai à l'aide de CommandLineRunner.
 */
@SpringBootApplication
public class SpringStockMvcApplication implements CommandLineRunner {

	// ==================== ATTRIBUTS ====================

	private final ArticleRepository articleRepository;
	private final CategoryRepository categoryRepository;

	// ==================== CONSTRUCTEUR ====================

	/**
	 * Initialise l'application avec les repositories des articles et des catégories.
	 * L'injection de dépendance est réalisée automatiquement par Spring.
	 *
	 * @param articleRepository repository permettant l'accès aux articles
	 * @param categoryRepository repository des catégories
	 */
	public SpringStockMvcApplication(ArticleRepository articleRepository,
									 CategoryRepository categoryRepository) {
		this.articleRepository = articleRepository;
		this.categoryRepository = categoryRepository;
	}

	// ==================== POINT D'ENTRÉE ====================

	/**
	 * Point d'entrée de l'application.
	 * Démarre Spring Boot et initialise le contexte Spring.
	 *
	 * @param args arguments passés en ligne de commande
	 */
	public static void main(String[] args) {
		SpringApplication.run(SpringStockMvcApplication.class, args);
	}

	// ==================== JEU D'ESSAI ====================

	/**
	 * Méthode exécutée automatiquement au démarrage de l'application grâce à l'interface CommandLineRunner.
	 *
	 * @param args arguments passés en ligne de commande
	 */
	@Override
	public void run(String... args) {

		// Les anciens jeux d'essai sont documentés dans docs/jeu-essai.md

		// Affichage des catégories enregistrées
		categoryRepository.findAll().forEach(System.out::println);

		// Affichage des articles enregistrés
		articleRepository.findAll().forEach(System.out::println);
	}
}