# Gestion d'école – Projet JEE (ecole2026)

Application web Java EE de gestion d'une école : élèves, chambres, livres, unités de valeur (UV) et inscriptions. Elle suit une architecture **MVC** avec un contrôleur unique (servlet), une couche métier, une couche d'accès aux données (DAO) et des vues JSP/JSTL.

## Sommaire

- [Fonctionnalités](#fonctionnalités)
- [Technologies](#technologies)
- [Structure du dépôt](#structure-du-dépôt)
- [Architecture](#architecture)
- [Modèle de données](#modèle-de-données)
- [Installation et lancement](#installation-et-lancement)
- [Utilisation](#utilisation)
- [Conventions de code de retour](#conventions-de-code-de-retour)
- [Tests](#tests)
- [Limites connues et pistes d'amélioration](#limites-connues-et-pistes-damélioration)

## Fonctionnalités

| Domaine | Actions disponibles |
|---|---|
| **Élèves** | Lister tous les élèves, rechercher par numéro, ajouter, modifier, supprimer |
| **Chambres** | Lister toutes les chambres |
| **Livres** | Lister tous les livres |
| **UV** | Lister toutes les UV |
| **Inscriptions** | Lister toutes les inscriptions (élève, UV, note) |

La couche DAO propose en plus des recherches supplémentaires (par nom, âge, numéro de chambre, chambres libres, livres disponibles, chambres au-dessus d'un prix, etc.) qui ne sont pas toutes encore exposées dans l'interface web.

## Technologies

- **Java 17** (JavaSE-17)
- **Servlet 3.1 / JSP / JSTL 1.2** (`jstl-1.2.jar`, `taglibs-standard-impl-1.2.5.jar`)
- **Apache Tomcat 9.0**
- **MySQL** + pilote JDBC `mysql-connector-java-5.1.7`
- **Eclipse IDE for Enterprise Java** (projets Dynamic Web / Java)

## Structure du dépôt

Le dépôt est un *workspace* Eclipse contenant plusieurs projets :

```
.
├── EcoleModel/          # Couche modèle : beans, DAO, utilitaires BD, wrappers, tests
│   └── src/com/s4m/jee/ecole/
│       ├── beans/       #   Eleve, Chambre, Livre, Uv, Inscrit
│       ├── dao/         #   EleveDao, ChambreDao, LivreDao, UvDao, InscritDao
│       ├── utils/       #   DBAction (connexion), DBHelper (requêtes paramétrées), ActionCode
│       ├── wrappers/    #   *Wrap / *LstWrap : {objet(s), codeaction}
│       └── test/        #   Classes de test des DAO (méthodes main)
├── EcoleInterface/      # Application web (projet Dynamic Web)
│   ├── src/.../inter/
│   │   ├── controleur/  #   ControleurPrincipal (servlet unique)
│   │   └── metier/      #   EleveMetier, ChambreMetier, LivreMetier, UvMetier, InscritMetier
│   └── WebContent/      #   JSP, ressources (campus.jpg), WEB-INF (menu, taglibs, lib/*.jar)
├── EcoleModel_2/        # Version antérieure / alternative du modèle
├── FirstDWProjectEE/    # Projet d'initiation (BonjourServlet)
└── Servers/, apache-tomcat-9.0.100/, .metadata/   # Config Eclipse/Tomcat locale (ignorés par Git)
```

`EcoleInterface` dépend de `EcoleModel` (et de `FirstDWProjectEE`) via son build path Eclipse.

## Architecture

```
Navigateur ──► JSP (formulaires / liens) ──► ControleurPrincipal ──► XxxMetier ──► XxxDao ──► DBHelper/DBAction ──► MySQL
                    ▲                              │                    │
                    └────── forward vers la JSP ◄──┴── attributs de requête
```

1. Chaque lien ou formulaire envoie un paramètre `idaction` à la servlet `ControleurPrincipal` (`/ControleurPrincipal`, GET ou POST).
2. Le contrôleur délègue à la classe métier correspondante, qui lit les paramètres, appelle le DAO et renvoie le nom de la JSP à afficher.
3. Le contrôleur fait un `forward` vers cette JSP.

Actions (`idaction`) gérées :

| `idaction` | Traitement |
|---|---|
| `getelevebynum` | Recherche d'un élève par numéro (`numelev`) |
| `addEleve` | Ajout d'un élève (`numelev`, `nomelev`, `agelev`, `adresselev`) |
| `deleteEleveBynum` | Suppression d'un élève |
| `getallEleves` | Liste des élèves |
| `updateeleve` | Mise à jour d'un élève |
| `getallChambres` | Liste des chambres |
| `getallLivres` | Liste des livres |
| `getallUvs` | Liste des UV |
| `getallInscrits` | Liste des inscriptions |

Les requêtes SQL passent par `DBHelper`, qui utilise des **`PreparedStatement`** (protection contre l'injection SQL, apostrophes gérées) et ouvre/ferme la connexion à chaque appel.

## Modèle de données

Base MySQL : **`ecole2026`**. Tables déduites des beans et des DAO :

| Table | Colonnes | Remarques |
|---|---|---|
| `eleve` | `num` (PK), `no`, `nom`, `age`, `adresse` | `no` = chambre occupée (`NULL` si aucune) |
| `chambre` | `no` (PK), `num`, `prix` | `num` = élève occupant (`NULL`/vide si libre) |
| `livre` | `cote` (PK), `num`, `titre`, `datepret` | `num` = emprunteur (`NULL`/vide si disponible) |
| `uv` | `code` (PK), `nbh`, `coord` | `nbh` = nombre d'heures |
| `inscrit` | `num`, `code`, `note` | Association élève ↔ UV avec note |

> Le script SQL de création n'est pas versionné dans le dépôt : vérifiez les types exacts de colonnes dans vos DAO avant de créer la base.

## Installation et lancement

### Prérequis

- JDK 17
- Eclipse IDE for Enterprise Java and Web Developers
- Apache Tomcat 9.0 (configuré dans Eclipse)
- MySQL en écoute sur `localhost:3306`

### Étapes

1. **Cloner le dépôt** puis l'ouvrir comme workspace Eclipse (ou `File > Import > Existing Projects into Workspace`) en important `EcoleModel`, `EcoleInterface` et `FirstDWProjectEE`.
2. **Créer la base** :
   ```sql
   CREATE DATABASE ecole2026 CHARACTER SET utf8mb4;
   ```
   puis créer les tables décrites ci-dessus et y insérer quelques données.
3. **Configurer la connexion** dans `EcoleModel/src/com/s4m/jee/ecole/utils/DBAction.java` :
   ```java
   private static final String dbPath   = "jdbc:mysql://localhost:3306/ecole2026";
   private static final String user     = "root";
   private static final String password = "root";
   ```
   (adapter le port, l'utilisateur et le mot de passe à votre installation, par exemple le port 8889 sous macOS/MAMP).
4. **Vérifier le build path** de `EcoleInterface` : runtime Tomcat 9.0, JRE 17, projet `EcoleModel` présent. Le pilote MySQL et les JAR JSTL se trouvent déjà dans `EcoleInterface/WebContent/WEB-INF/lib/`.
5. **Déployer** : clic droit sur `EcoleInterface` > *Run As > Run on Server* > Tomcat v9.0.
6. Ouvrir <http://localhost:8080/EcoleInterface/>.

## Utilisation

La page d'accueil (`index.jsp`) et le menu commun (`WEB-INF/menu.jsp`) donnent accès à :

- **Menu** : accueil avec recherche d'un élève par numéro
- **Add Eleve** : formulaire d'ajout (`addeleve.jsp`)
- **Eleves / Chambres / Livres / UV / Inscriptions** : listes complètes

Exemples d'URL directes :

```
http://localhost:8080/EcoleInterface/ControleurPrincipal?idaction=getallEleves
http://localhost:8080/EcoleInterface/ControleurPrincipal?idaction=getallChambres
```

## Conventions de code de retour

Communes à tous les DAO (`utils/ActionCode`) :

| Code | Signification |
|---|---|
| `1` | Succès : au moins un résultat |
| `0` | Aucun résultat / aucune ligne modifiée |
| `-1` | Erreur SQL ou de connexion |
| `-2` | Autre erreur, ou clé déjà existante (erreur MySQL 1062) |

- Les méthodes de lecture renvoient un **wrapper** `{objet(s), codeaction}` (`EleveWrap`, `EleveLstWrap`, …).
- Les méthodes `add / update / delete` renvoient le **nombre de lignes touchées** (`1` = OK) ou un code d'erreur.

## Tests

Les tests des DAO sont des classes à exécuter via `main` (*Run As > Java Application*), dans `EcoleModel/src/com/s4m/jee/ecole/test/` : `EleveDaoTest`, `ChambreDaoTest`, `LivreDaoTest`, `UvDaoTest`, `InscritDaoTest`, `EleveTest`. Ils nécessitent une base `ecole2026` accessible et alimentée.

## Limites connues et pistes d'amélioration

- Identifiants de base de données écrits en dur dans `DBAction` (à externaliser, ex. fichier de configuration ou `DataSource` JNDI).
- Connexion unique statique, non adaptée à un usage concurrent (envisager un pool de connexions).
- `ControleurPrincipal` redirige par défaut vers `/WEB-INF/error.jsp`, qui n'existe pas encore ; un `idaction` absent provoque une `NullPointerException`.
- Chambres, livres, UV et inscriptions sont en lecture seule côté interface.
- Pas de script SQL d'initialisation ni de tests automatisés (JUnit).
- Pilote JDBC 5.1.7 ancien : passer à `mysql-connector-j` 8.x (`com.mysql.cj.jdbc.Driver`).

## Auteur

Emma-Rose Soubeste – projet réalisé dans le cadre de la formation JEE / persistance.
