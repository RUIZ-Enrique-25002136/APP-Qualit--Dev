Le Singleton est un patron de conception, garantissant une instance unique d'une classe dans toute l'application/code. Et il fournit une varaible globale de cette instance.

Pour un exemple plus parlant de celui-ci, voici un programme Java l'implémentant :

public class Database{
    private static Database instance;
    private Database() {...} 
    //Constructeur privé pour ne pas pouvoir instancier plusieurs instances de la classe.
    public static Database getInstance(){
        if(instance == null){
            instance = new Database();
        }
        return instance;
    }
}

Ceci est la structure de base du singleton en Java.
Le problème de cette approche est si dans un thread, deux appels sont effectués simultanément deux objets sont crées (à cause de la vérification nulle) et qu'ils sont appelés au même moment.

On va voir les autres impléménetations, afin de pouvoir s'adapter au multi-threading, 

D'autres implémentation possible : 

- L'initialisation anticipée : 

public class Database(){
    private static final Configuration instance = new Database ();
    private class Database (){
    ...
    }
    public static Database getInstance(){
        return instance;
    }
}

Les deux avantages du codes sont la simplicité de celui-ci et qu'il est thread-safe (marche pour les threads), cependant lors de l'instantation de la classe celle-ci créée une instance même si elle n'est pas utilisé, peut être lourd si la création de l'objet demande de la lecture, une connexion...

- L'initialisation paresseuse

C'est la structure que l'on a pu voir en définition du Singleton.

- Méthode synchronisé

public class Database(){
    private static Database instance;
    private Database();
    public static synchronized Database getInstance(){
     if (instance == null){
     instance = new Database();
     }
     return instance;
    }
}

Déjà synchronised permet que si deux threads agissent en même temps celui-ci est mise à jour pour les deux.
(on enlève le problème d'instantiation nulle et la mise à jour pour Database fait par exemple par le thread 1 est visible maintenant pour le 2).

Donc Thread-safe mais très coûteux, on recharge l'instance à chaque mise à jour et pour chaque thread.


-Doubled-checked locking

public class Configuration {
    private static volatile Configuration instance;

    private Database(){}

    public static Database getInstance() {
        if (instance == null) {
            synchronized (Database.class) {
                if (instance == null) {
                    instance = new Configuration();
                }
            }
        }
        return instance;
    }
}

Volatile permet de directement rendre visible les modifications à la variable associé.
Si on l'oublie, on risuqe d'appler un objet paritellement construit (très dangereux).

- Le pattern Bill Pugh

  public class Database {
    private Database() { }

    private static class Holder {
        private static final Database INSTANCE = new Database();
    }


    public static Database getInstance() {
        return Holder.INSTANCE;
    }
}

Le holder n'est chargé que par getInstance la première que celui-ci est appelé, il est donc chargé une fois (chargement paresseux) et se synchronise directement car il reste en mémoire.

Ceci est l'implémenetation recommandé.

- Le singleton Enum

  public enum Database {
    INSTANCE;

    public void Database() {
        // ...
    }
}

// Utilisation :
Database.INSTANCE.faireQuelqueChose();

Cette approche est aussi recomandée pour des failles que le pattern Bill Pugh n'évtie pas : 

Sérialisation : 

désérialiser un Singleton « classique » peut créer une seconde instance si readResolve() n'est pas implémenté correctement. Les enums gèrent cela nativement et correctement.

Réflexion : 

l'API java.lang.reflect permet normalement de forcer l'appel d'un constructeur privé pour créer une seconde instance. La JVM interdit explicitement cette manipulation pour les enums.

Le seul problème de cette implémetation est la nature du enum (pas d'extension possible).

Avantages et incovénients : 
