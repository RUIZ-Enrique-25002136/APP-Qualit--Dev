Le **Singleton** est un patron de conception, garantissant une instance unique d'une classe dans toute l'application. Il fournit une variable globale de cette instance.

## Structure de base

Pour un exemple plus parlant de celui-ci, voici un programme Java l'implémentant :

```java
public class Database {
    private static Database instance;

    private Database() { ... }
    // Constructeur privé pour ne pas pouvoir instancier plusieurs instances de la classe.

    public static Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }
}
```

Ceci est la structure de base du Singleton en Java.

### Problème du multi-threading

Le problème de cette approche est que si, dans deux threads, deux appels sont effectués simultanément, deux objets sont créés (à cause de la vérification nulle non protégée) alors qu'ils sont appelés au même moment.

On va voir d'autres implémentations, afin de pouvoir s'adapter au multi-threading.

## Autres implémentations possibles

### Initialisation anticipée

```java
public class Database {
    private static final Database instance = new Database();

    private Database() { ... }

    public static Database getInstance() {
        return instance;
    }
}
```

Les deux avantages de ce code sont sa simplicité et le fait qu'il est thread-safe (il fonctionne avec les threads). Cependant, lors du chargement de la classe, celle-ci crée une instance même si elle n'est pas utilisée, ce qui peut être lourd si la création de l'objet demande de la lecture, une connexion, etc.

### Initialisation paresseuse

C'est la structure que l'on a pu voir dans la définition du Singleton.

### Méthode synchronisée

```java
public class Database {
    private static Database instance;

    private Database() { ... }

    public static synchronized Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }
}
```

`synchronized` permet que, si deux threads agissent en même temps, celui-ci soit mis à jour pour les deux (on élimine le problème d'instanciation nulle, et la mise à jour de `Database` faite par exemple par le thread 1 est désormais visible pour le thread 2).

Donc thread-safe, mais très coûteux : on recharge l'instance à chaque appel, pour chaque thread.

### Double-checked locking

```java
public class Database {
    private static volatile Database instance;

    private Database() { ... }

    public static Database getInstance() {
        if (instance == null) {
            synchronized (Database.class) {
                if (instance == null) {
                    instance = new Database();
                }
            }
        }
        return instance;
    }
}
```

`volatile` permet de rendre directement visibles les modifications faites à la variable associée. Si on l'oublie, on risque d'appeler un objet partiellement construit (très dangereux).

### Le pattern Bill Pugh

```java
public class Database {
    private Database() { }

    private static class Holder {
        private static final Database INSTANCE = new Database();
    }

    public static Database getInstance() {
        return Holder.INSTANCE;
    }
}
```

Le `Holder` n'est chargé que par `getInstance()`, la première fois que celui-ci est appelé : il est donc chargé une fois (chargement paresseux) et reste synchronisé de fait, puisqu'il demeure en mémoire.

Ceci est l'implémentation recommandée.

### Le Singleton par Enum

```java
public enum Database {
    INSTANCE;

    public void faireQuelqueChose() {
        // ...
    }
}

// Utilisation :
Database.INSTANCE.faireQuelqueChose();
```

Cette approche est aussi recommandée, pour des failles que le pattern Bill Pugh n'évite pas :

**Sérialisation** : désérialiser un Singleton « classique » peut créer une seconde instance si `readResolve()` n'est pas implémenté correctement. Les enums gèrent cela nativement et correctement.

**Réflexion** : l'API `java.lang.reflect` permet normalement de forcer l'appel d'un constructeur privé pour créer une seconde instance. La JVM interdit explicitement cette manipulation pour les enums.

Le seul problème de cette implémentation est la nature de l'enum (pas d'extension possible).

## Protection contre la sérialisation et la réflexion

- **Sérialisation** : désérialiser un Singleton « classique » peut créer une seconde instance si `readResolve()` n'est pas implémenté correctement. Les enums gèrent cela nativement et correctement.
- **Réflexion** : l'API `java.lang.reflect` permet normalement de forcer l'appel d'un constructeur privé pour créer une seconde instance. La JVM interdit explicitement cette manipulation pour les enums.

---

### Avantages et inconvénients du Singleton par enum

| Avantages | Inconvénients |
| --- | --- |
| Thread-safe par construction, sans synchronisation à écrire soi-même (chargement de classe atomique garanti par la JVM) | Ne peut pas hériter d'une autre classe (une enum étend implicitement `java.lang.Enum`), seulement implémenter des interfaces |
| Protégé nativement contre la réflexion : la JVM interdit d'instancier une seconde fois une constante d'enum | Usage sémantiquement détourné : une enum est conçue pour représenter un ensemble fixe de constantes, pas pour implémenter un patron créationnel |
| Protégé nativement contre la désérialisation en double, sans `readResolve()` à écrire | Peut surprendre à la lecture du code si l'équipe n'est pas familière avec cette convention |
| Code concis, peu de risque d'erreur d'implémentation | Reste, comme tout Singleton, difficile à substituer par un double de test (mock) dans les tests unitaires |
| Chargement paresseux : l'instance n'est créée qu'au premier accès réel à l'enum | Peu adapté si le Singleton doit un jour devenir configurable ou multi-instance (changement d'architecture plus coûteux) |

### Regard critique

Le Singleton par enum est largement considéré comme l'implémentation la plus sûre techniquement : il règle d'un coup les deux failles (sérialisation, réflexion) que même le pattern Bill Pugh (holder statique) ne couvre pas, sans code supplémentaire à maintenir.

Techniquement robuste, l'enum ne corrige pas les défauts de fond du Singleton (état global, couplage fort, tests difficiles), et son usage détourne la sémantique native de l'enum.
