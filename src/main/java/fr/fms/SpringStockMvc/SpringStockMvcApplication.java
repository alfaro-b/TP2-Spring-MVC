package fr.fms.SpringStockMvc;

import fr.fms.SpringStockMvc.dao.ArticleRepository;
import fr.fms.SpringStockMvc.entities.Article;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


/**
 * Classe principale de l'application de gestion de stock.
 * Permet de démarrer Spring Boot et d'exécuter un jeu d'essai à l'aide de CommandLineRunner.
 */
@SpringBootApplication
public class SpringStockMvcApplication implements CommandLineRunner {

	// ==================== ATTRIBUTS ====================

	private final ArticleRepository articleRepository;

	// ==================== CONSTRUCTEUR ====================

	/**
	 * Initialise l'application avec le repository des articles.
	 * L'injection de dépendance est réalisée automatiquement par Spring.
	 *
	 * @param articleRepository repository permettant l'accès aux articles
	 */
	public SpringStockMvcApplication(ArticleRepository articleRepository) {
		this.articleRepository = articleRepository;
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
	 * Permet d'insérer et de consulter des articles de test.
	 *
	 * @param args arguments passés en ligne de commande
	 */
	@Override
	public void run(String... args) {
		// Insertion du jeu de données de test
		// À commenter après la première exécution pour éviter les doublons
//		articleRepository.save(new Article(null, "Samsung S50", "Samsung", 300));
//		articleRepository.save(new Article(null, "IPhone51", "Apple", 400));
//		articleRepository.save(new Article(null, "Huawei P33", "Huawei", 200));
//		articleRepository.save(new Article(null, "Xiaomi MachinTruc63", "Xiaomi", 500));

		// Récupération et affichage de tous les articles en console
		articleRepository.findAll().forEach(System.out::println);
	}
}
