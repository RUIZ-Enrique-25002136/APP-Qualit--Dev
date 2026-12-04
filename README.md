# TD5 — Exposé sur les modèles de conception (Design Patterns)

> **Module** : Qualité de développement (R3.04) — APP  
> **Modèles attribués** : **Singleton** (Création) & **Visiteur** (Comportement)

---

## Lire le Wiki

👉 **Accès direct au Wiki GitHub** : https://github.com/RUIZ-Enrique-25002136/APP-Qualit--Dev/wiki

- [Accueil](https://github.com/RUIZ-Enrique-25002136/APP-Qualit--Dev/wiki)
- [Patron de conception Singleton](https://github.com/RUIZ-Enrique-25002136/APP-Qualit--Dev/wiki/Singleton)
- [Patron de conception Visiteur](https://github.com/RUIZ-Enrique-25002136/APP-Qualit--Dev/wiki/Visiteur)
- [Sources et bibliographie](https://github.com/RUIZ-Enrique-25002136/APP-Qualit--Dev/wiki/Sources)

---

## Arborescence du dépôt

```text
APP-Qualit--Dev/
├── README.md                 # Guide du dépôt GitHub
├── wiki/                     # Copie des pages du wiki au format Wikitexte (MediaWiki)
│   ├── Accueil.mediawiki
│   ├── Singleton.mediawiki
│   ├── Visiteur.mediawiki
│   └── Sources.mediawiki
└── src/                      # Exemples d'implémentation Java
    ├── singleton/
    └── visiteur/
```

---

## Compiler et exécuter les exemples Java

Depuis la racine du dépôt :

```bash
# Exemple Singleton
javac -d out src/singleton/*.java
java -cp out singleton.MainSingleton

# Exemple Visiteur
javac -d out src/visiteur/*.java
java -cp out visiteur.MainVisiteur
```
