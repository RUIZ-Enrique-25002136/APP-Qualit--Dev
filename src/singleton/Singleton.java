package singleton;

/**
 * Squelette du modèle de conception Singleton (famille : Création).
 * TODO : Compléter l'implémentation (lazy / eager / thread-safe) et ajouter des méthodes métier.
 */
public class Singleton {

    // TODO : Déclarer l'attribut privé et statique contenant l'unique instance
    private static Singleton instance;

    // Constructeur privé pour empêcher l'instanciation depuis l'extérieur
    private Singleton() {
        // TODO : Initialiser les éventuels attributs métier (ex: configuration, compteur...)
    }

    /**
     * Point d'accès global à l'unique instance.
     * TODO : Implémenter la création paresseuse (lazy) et réfléchir au cas multithread.
     */
    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }

    // TODO : Ajouter une méthode métier d'exemple pour illustrer l'utilisation du Singleton
    public void afficherInfo() {
        System.out.println("TODO : Afficher l'état ou l'action du Singleton.");
    }
}
