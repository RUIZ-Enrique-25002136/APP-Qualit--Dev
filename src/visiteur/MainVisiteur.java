package visiteur;

import java.util.List;

/**
 * Classe de démonstration du pattern Visiteur.
 */
public class MainVisiteur {

    public static void main(String[] args) {
        List<Element> formes = List.of(
                new Cercle(5.0),
                new Rectangle(4.0, 3.0)
        );

        Visiteur calculAire = new CalculAireVisiteur();

        for (Element forme : formes) {
            forme.accept(calculAire);
        }

        // TODO : Ajouter un deuxième visiteur (ex: ExportXMLVisiteur) pour montrer
        // qu'on peut ajouter une nouvelle opération sans modifier Cercle ni Rectangle.
    }
}
