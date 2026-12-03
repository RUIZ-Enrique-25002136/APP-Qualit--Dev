package singleton;

/**
 * Classe de démonstration du pattern Singleton.
 */
public class MainSingleton {

    public static void main(String[] args) {
        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();

        // TODO : Vérifier et afficher que s1 et s2 référencent bien la même instance (s1 == s2)
        System.out.println("Même instance ? " + (s1 == s2));
        s1.afficherInfo();
    }
}
