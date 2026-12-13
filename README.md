# Industrial Manager — Java POO

Application console Java pour gérer un parc d’équipements industriels, les techniciens et les interventions de maintenance.

## Présentation

Le projet met en pratique la programmation orientée objet à travers plusieurs types d’équipements (machines, robots et capteurs), des fiches techniques, des techniciens et un système de suivi des interventions.

## Fonctionnalités

- Ajouter, afficher, rechercher, modifier et supprimer des équipements.
- Filtrer les équipements par état et trier par coût de maintenance.
- Gérer les techniciens et vérifier leur disponibilité.
- Créer et clôturer des interventions en contrôlant la spécialité du technicien.
- Consulter l’historique des interventions.
- Détecter les anomalies des capteurs.
- Afficher un tableau de bord du parc industriel.
- Exporter et importer les équipements au format CSV.
- Générer un rapport industriel au format texte.
- Gérer des exceptions métier personnalisées.

## Technologies

- Java (JDK 17 ou supérieur)
- Programmation orientée objet
- CSV pour l’import/export
- Mermaid pour le diagramme UML

## Structure du dépôt

```text
IndustrialManager/
├── src/                    # Code source Java
├── tests/                  # Scénarios de tests manuels
├── screenshots/            # Captures illustrant les fonctionnalités
├── docs/
│   └── Rapport-projet.pdf  # Rapport du projet
├── UML_Class_Diagram.md    # Diagramme de classes Mermaid
├── .gitignore
└── README.md
```

## Prérequis

- Installer un JDK 17 ou supérieur.
- Vérifier l’installation dans un terminal :

```bash
java --version
javac --version
```

## Compilation et exécution

Depuis le dossier racine du projet :

**Windows PowerShell**

```powershell
New-Item -ItemType Directory -Force build
javac -encoding UTF-8 -d build src\*.java
java -cp build Main
```

**Linux / macOS**

```bash
mkdir -p build
javac -encoding UTF-8 -d build src/*.java
java -cp build Main
```

Le dossier `build/` est généré lors de la compilation et n’a pas besoin d’être versionné.

## Données de démonstration

Au démarrage, l’application initialise automatiquement six équipements (deux machines, deux robots et deux capteurs) ainsi que trois techniciens. Les exports CSV et le rapport texte sont générés à la demande depuis le menu et sont ignorés par Git.

## Tests

Les scénarios de validation sont décrits dans [`tests/SCENARIOS_DE_TEST.md`](tests/SCENARIOS_DE_TEST.md). Les captures correspondantes se trouvent dans [`screenshots/`](screenshots/).

## Diagramme UML

Le diagramme de classes est disponible dans [`UML_Class_Diagram.md`](UML_Class_Diagram.md) et peut être affiché directement sur GitHub grâce à Mermaid.

## Auteur

Hafsa Tamazmouti
