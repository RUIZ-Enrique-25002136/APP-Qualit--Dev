package visiteur;

/**
 * Élément concret : Rectangle.
 */
public class Rectangle implements Element {

    private final double largeur;
    private final double hauteur;

    public Rectangle(double largeur, double hauteur) {
        this.largeur = largeur;
        this.hauteur = hauteur;
    }

    public double getLargeur() {
        return largeur;
    }

    public double getHauteur() {
        return hauteur;
    }

    @Override
    public void accept(Visiteur visiteur) {
        // Double dispatch : l'élément délègue au visiteur en passant son type concret (this)
        visiteur.visit(this);
    }
}
