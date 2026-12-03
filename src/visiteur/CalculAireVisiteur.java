package visiteur;

/**
 * Visiteur concret : calcul de l'aire des formes.
 * TODO : Compléter les calculs d'aire et éventuellement créer un second visiteur (ex: ExportXMLVisiteur).
 */
public class CalculAireVisiteur implements Visiteur {

    @Override
    public void visit(Cercle cercle) {
        // TODO : Calculer et afficher l'aire du cercle (Math.PI * r * r)
        System.out.println("TODO : Calcul de l'aire du cercle de rayon " + cercle.getRayon());
    }

    @Override
    public void visit(Rectangle rectangle) {
        // TODO : Calculer et afficher l'aire du rectangle (largeur * hauteur)
        System.out.println("TODO : Calcul de l'aire du rectangle "
                + rectangle.getLargeur() + " x " + rectangle.getHauteur());
    }
}
