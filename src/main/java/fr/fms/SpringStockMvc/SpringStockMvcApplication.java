package fr.fms.SpringStockMvc;

import fr.fms.SpringStockMvc.dao.ArticleRepository;
import fr.fms.SpringStockMvc.dao.CategoryRepository;
import fr.fms.SpringStockMvc.entities.Category;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.List;


/**
 * Classe principale de l'application de gestion de stock.
 * Permet de démarrer Spring Boot et d'exécuter un jeu d'essai à l'aide de CommandLineRunner.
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
	 * @param categoryRepository repository permettant l'accès aux catégories
	 */
	public SpringStockMvcApplication(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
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
	 * Permet d'insérer et de consulter des données de test (articles et catégories).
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

		// Ajout d'articles supplémentaires pour tester la pagination
//		articleRepository.save(new Article(null, "Galaxy A55", "Samsung", 350));
//		articleRepository.save(new Article(null, "Galaxy S24", "Samsung", 800));
//		articleRepository.save(new Article(null, "iPhone 15", "Apple", 850));
//		articleRepository.save(new Article(null, "iPhone 16", "Apple", 950));
//		articleRepository.save(new Article(null, "iPad Air", "Apple", 650));
//		articleRepository.save(new Article(null, "Redmi Note 13", "Xiaomi", 220));
//		articleRepository.save(new Article(null, "Xiaomi 14", "Xiaomi", 700));
//		articleRepository.save(new Article(null, "Pixel 8", "Google", 550));
//		articleRepository.save(new Article(null, "Pixel 9", "Google", 750));
//		articleRepository.save(new Article(null, "Pura 70", "Huawei", 600));
//		articleRepository.save(new Article(null, "ThinkPad E14", "Lenovo", 850));
//		articleRepository.save(new Article(null, "Inspiron 15", "Dell", 650));
//		articleRepository.save(new Article(null, "Vivobook 15", "Asus", 580));

		// Récupération et affichage de tous les articles en console
		articleRepository.findAll().forEach(System.out::println);


		// Création et enregistrement des catégories
//		Category smartphones = categoryRepository.save(
//				new Category(null, "Smartphones"));
//
//		Category tablets = categoryRepository.save(
//				new Category(null, "Tablettes"));
//
//		Category computers = categoryRepository.save(
//				new Category(null, "Ordinateurs"));

		// Affichage des catégories enregistrées
//		categoryRepository.findAll().forEach(System.out::println);

		// Récupération des catégories existantes
//		Category smartphones = categoryRepository.findById(1L).orElseThrow();
//		Category tablets = categoryRepository.findById(2L).orElseThrow();
//		Category computers = categoryRepository.findById(3L).orElseThrow();

		// Association des articles déjà créés à leurs catégories
		// Association des smartphones à leur catégorie
//		articleRepository.findAllById(
//						List.of(1L, 2L, 3L, 5L, 6L, 7L, 8L, 10L, 11L, 12L, 13L, 14L, 18L))
//				.forEach(article -> {
//					article.setCategory(smartphones);
//					articleRepository.save(article);
//				});

		// Association des tablettes à leur catégorie
//		articleRepository.findAllById(List.of(9L))
//				.forEach(article -> {
//					article.setCategory(tablets);
//					articleRepository.save(article);
//				});

		// Association des ordinateurs à leur catégorie
//		articleRepository.findAllById(List.of(15L, 16L, 17L))
//				.forEach(article -> {
//					article.setCategory(computers);
//					articleRepository.save(article);
//				});

		// Affichage des articles après association aux catégories
		articleRepository.findAll().forEach(System.out::println);
	}
}
