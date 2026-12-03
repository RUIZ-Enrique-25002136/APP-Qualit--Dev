package visiteur;

/**
 * Interface Visiteur (famille : Comportement).
 * Déclare une méthode visit(...) par classe d'élément concrète.
 */
public interface Visiteur {

    void visit(Cercle cercle);

    void visit(Rectangle rectangle);
}
