package visiteur;

/**
 * Élément concret : Cercle.
 */
public class Cercle implements Element {

    private final double rayon;

    public Cercle(double rayon) {
        this.rayon = rayon;
    }

    public double getRayon() {
        return rayon;
    }

    @Override
    public void accept(Visiteur visiteur) {
        // Double dispatch : l'élément délègue au visiteur en passant son type concret (this)
        visiteur.visit(this);
    }
}
