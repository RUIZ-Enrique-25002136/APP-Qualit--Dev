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

- L'implémentation anticipée : 

public class Database(){
    private static final Configuration instance = new Database ();
    private class Database (){
    ...
    }
    public static Database getInstance(){
        return instance;
    }
}

Les deux avantages du codes sont la simplicité de celui-ci et qu'il est thread-safe (marche pour les threads), cependant lors de l'instantation de la classe celle-ci créée une instance même si elle n'est pas utilisé, puet être lourd si la création de l'objet demande de la lecture, une connexion...







