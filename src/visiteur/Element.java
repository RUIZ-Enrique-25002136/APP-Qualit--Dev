package visiteur;

/**
 * Interface Element du pattern Visiteur.
 * Chaque élément visitable doit accepter un Visiteur.
 */
public interface Element {

    void accept(Visiteur visiteur);
}
