# Diagramme de classes 

```mermaid
classDiagram
class Equipement {
  <<abstract>>
  -int id
  -String nom
  -String fabricant
  -int anneeInstallation
  -double prixAchat
  -String etat
  -FicheTechnique ficheTechnique
  +calculerCoutMaintenance()* double
  +calculerConsommation()* double
  +changerEtat(String) void
}
class Machine
class Robot
class Capteur
class FicheTechnique
class Technicien
class Intervention
class GestionnaireIndustriel
class Maintenable {
  <<interface>>
  +effectuerMaintenance() void
  +necessiteMaintenance() boolean
}
class Diagnostiquable {
  <<interface>>
  +detecterAnomalie() boolean
  +afficherDiagnostic() void
}
Equipement <|-- Machine
Equipement <|-- Robot
Equipement <|-- Capteur
Machine ..|> Maintenable
Robot ..|> Maintenable
Capteur ..|> Diagnostiquable
Equipement *-- FicheTechnique
Intervention --> Equipement
Intervention --> Technicien
GestionnaireIndustriel o-- Equipement
GestionnaireIndustriel o-- Technicien
GestionnaireIndustriel o-- Intervention
```
