# TD5 — Exposé sur les modèles de conception (Design Patterns)

> **Module** : Qualité de développement (R3.04) — APP  
> **Modèles attribués** : **Singleton** (Création) & **Visiteur** (Comportement)

---

## Arborescence du dépôt

```text
APP-Qualit--Dev/
├── README.md                 # Guide du dépôt GitHub
├── wiki/                     # Pages du wiki au format Wikitexte (MediaWiki)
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

---

## Utiliser les fichiers Wikitexte

Les fichiers du dossier `wiki/` utilisent la syntaxe **Wikitexte (MediaWiki)** (`== Titre ==`, `'''gras'''`, `[[Lien]]`, `<syntaxhighlight lang="java">`, `{| class="wikitable"`).  
Vous pouvez les éditer ici à plusieurs via Git, puis copier/coller leur contenu dans votre wiki (ou les pousser dans le dépôt GitHub Wiki en format **MediaWiki**).
