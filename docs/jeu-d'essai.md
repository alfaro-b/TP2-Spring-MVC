# Jeu de données de test — Spring MVC

## Objectif

Conservation des différents jeux d'essai réalisés dans la classe
`SpringStockMvcApplication` au cours du TP.

Les instructions sont exécutées au démarrage de l'application grâce
à l'interface `CommandLineRunner` et à sa méthode `run()`.

Les insertions sont commentées après leur première exécution afin
d'éviter les doublons en base de données.

## 1. Création des articles

### Insertion du jeu de données initial

Utilisation de la méthode `save()` héritée de `JpaRepository`.

```java
articleRepository.save(new Article(null, "Samsung S50", "Samsung", 300));
articleRepository.save(new Article(null, "IPhone51", "Apple", 400));
articleRepository.save(new Article(null, "Huawei P33", "Huawei", 200));
articleRepository.save(new Article(null, "Xiaomi MachinTruc63", "Xiaomi", 500));
```

L'identifiant est initialisé à `null` car il est généré
automatiquement par la base de données.

### Ajout d'articles supplémentaires pour tester la pagination

```java
articleRepository.save(new Article(null, "Galaxy A55", "Samsung", 350));
articleRepository.save(new Article(null, "Galaxy S24", "Samsung", 800));
articleRepository.save(new Article(null, "iPhone 15", "Apple", 850));
articleRepository.save(new Article(null, "iPhone 16", "Apple", 950));
articleRepository.save(new Article(null, "iPad Air", "Apple", 650));
articleRepository.save(new Article(null, "Redmi Note 13", "Xiaomi", 220));
articleRepository.save(new Article(null, "Xiaomi 14", "Xiaomi", 700));
articleRepository.save(new Article(null, "Pixel 8", "Google", 550));
articleRepository.save(new Article(null, "Pixel 9", "Google", 750));
articleRepository.save(new Article(null, "Pura 70", "Huawei", 600));
articleRepository.save(new Article(null, "ThinkPad E14", "Lenovo", 850));
articleRepository.save(new Article(null, "Inspiron 15", "Dell", 650));
articleRepository.save(new Article(null, "Vivobook 15", "Asus", 580));
```

### Récupération et affichage de tous les articles en console

```java
articleRepository.findAll().forEach(System.out::println);
```

### Notions utilisées

- `save()` : enregistrement d'une entité en base.
- `findAll()` : récupération de toutes les entités.
- `forEach()` : parcours d'une collection.
- `System.out::println` : référence de méthode permettant
  d'afficher chaque élément.

> Attention : ces insertions ont été réalisées avant l'ajout
> de l'attribut `category` dans l'entité Article.
> Le constructeur généré par Lombok comportait alors quatre paramètres.

## 2. Création des catégories

Après la création de l'entité `Category`, de `CategoryRepository`
et de la relation `@ManyToOne` dans `Article`, insertion de trois
catégories en base de données.

### Création et enregistrement des catégories

```java
Category smartphones = categoryRepository.save(
        new Category(null, "Smartphones"));

Category tablets = categoryRepository.save(
        new Category(null, "Tablettes"));

Category computers = categoryRepository.save(
        new Category(null, "Ordinateurs"));
```

La méthode `save()` retourne l'entité enregistrée,
avec son identifiant généré par la base de données.

### Affichage des catégories enregistrées

```java
categoryRepository.findAll().forEach(System.out::println);
```

À cette étape, les articles existants ne sont pas encore associés
à une catégorie. La colonne `category_id` contient la valeur `NULL`.

## 3. Association des articles existants à leurs catégories

Les articles étant déjà présents en base de données,
il n'est pas nécessaire de les supprimer ni de les recréer.

L'objectif est de modifier les articles existants en leur
attribuant une catégorie.

### Import nécessaire

```java
import java.util.List;
```

### Récupération des catégories existantes

```java
Category smartphones = categoryRepository.findById(1L).orElseThrow();
Category tablets = categoryRepository.findById(2L).orElseThrow();
Category computers = categoryRepository.findById(3L).orElseThrow();
```

### Association des smartphones à leur catégorie

```java
articleRepository.findAllById(
            List.of(1L, 2L, 3L, 5L, 6L, 7L, 8L, 10L, 11L, 12L, 13L, 14L, 18L))
        .forEach(article -> {
            article.setCategory(smartphones);
            articleRepository.save(article);
        });
```

### Association des tablettes à leur catégorie

```java
articleRepository.findAllById(List.of(9L))
        .forEach(article -> {
            article.setCategory(tablets);
            articleRepository.save(article);
        });
```

### Association des ordinateurs à leur catégorie

```java
articleRepository.findAllById(List.of(15L, 16L, 17L))
        .forEach(article -> {
            article.setCategory(computers);
            articleRepository.save(article);
        });
```

### Affichage des articles après association aux catégories

```java
articleRepository.findAll().forEach(System.out::println);
```

### Notions utilisées

| Méthode | Rôle |
|---|---|
| `findById()` | Récupération d'une entité par son identifiant sous forme d'Optional |
| `orElseThrow()` | Récupération de l'objet ou déclenchement d'une exception s'il est absent |
| `List.of()` | Création d'une liste d'identifiants |
| `findAllById()` | Récupération des entités correspondant aux identifiants fournis |
| `forEach()` | Parcours des articles récupérés |
| `setCategory()` | Modification de la catégorie d'un article |
| `save()` | Enregistrement de la modification en base |

Dans ce cas, Hibernate effectue une mise à jour (`UPDATE`)
des articles existants.

### Résultat obtenu

| Catégorie | Nombre d'articles |
|---|---:|
| Smartphones | 13 |
| Tablettes | 1 |
| Ordinateurs | 3 |
| **Total** | **17** |

Tous les articles sont désormais associés à une catégorie.

> Les identifiants utilisés correspondent aux données présentes
> dans la base stock au moment de la réalisation du TP.
> Ils doivent être vérifiés avant toute nouvelle exécution.

## 4. Injection des dépendances

Les repositories sont injectés dans la classe principale
par l'intermédiaire du constructeur.

```java
private final ArticleRepository articleRepository;
private final CategoryRepository categoryRepository;

/**
 * Initialise l'application avec les repositories des articles
 * et des catégories.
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
```

## 5. Exécution du jeu d'essai

```java
@Override
public void run(String... args) {
    // Instructions du jeu d'essai
}
```

L'interface `CommandLineRunner` permet d'exécuter automatiquement
la méthode `run()` au démarrage de l'application Spring Boot.

Les différents jeux d'essai sont conservés dans cette documentation
afin de garder une trace des manipulations réalisées et de permettre
le nettoyage de la classe principale.
