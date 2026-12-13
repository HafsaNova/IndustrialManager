# Scénarios de test à réaliser et captures à conserver

Les données initiales sont chargées automatiquement au démarrage.

1. **Tableau de bord initial** : choisir 14. Attendu : 6 équipements, valeur 471 000 DH, 5 équipements opérationnels, disponibilité 83,33 %.
2. **Recherche existante** : choisir 3, puis ID `1`. Attendu : détails de Machine CNC.
3. **Recherche inexistante** : choisir 3, puis ID `9999`. Attendu : aucun équipement trouvé.
4. **Diagnostic température** : choisir 13. Attendu : anomalie détectée (85,6 > 70).
5. **Diagnostic pression** : choisir 13. Attendu : aucune anomalie (maximum 2,8 < 3).
6. **Affecter Ahmed à la presse** : choisir 9, ID `2`, matricule `T001`, description `Réparation presse`, durée `2`. Attendu : intervention créée.
7. **Réutiliser Ahmed** : avant de terminer la première intervention, choisir 9 pour ID `1`, technicien `T001`. Attendu : refus car technicien indisponible (la presse est déjà en maintenance).
8. **Spécialité incompatible** : choisir 9, ID `1`, technicien `T002`. Attendu : refus, spécialité mécanique requise.
9. **Terminer intervention** : choisir 10, relever l'identifiant affiché puis le saisir. Attendu : intervention terminée, technicien de nouveau disponible, presse opérationnelle et coût historique conservé.
10. **Supprimer équipement lié** : choisir 5 puis ID `2`. Attendu : suppression refusée car l'équipement est associé à une intervention.

Captures à enregistrer dans ce dossier :
- `01_tableau_de_bord.png`
- `02_recherche.png`
- `03_diagnostics.png`
- `04_intervention_creee.png`
- `05_refus_technicien_indisponible.png`
- `06_intervention_terminee.png`
- `07_refus_suppression.png`

Les images doivent être prises après exécution réelle du programme dans VS Code.


## Tests supplémentaires
11. Option 15 : tri décroissant par coût de maintenance.
12. Option 16 : crée `equipements.csv` avec les caractéristiques détaillées.
13. Pour tester le chargement, conserver `equipements.csv`, relancer l'application puis choisir 17. Le programme remplace le parc courant par les équipements du fichier. Vérifier ensuite avec l’option 2.
14. Option 18 : crée `Rapport_Industriel.txt` avec les statistiques, le détail des équipements et l'historique.
15. Les exceptions personnalisées sont utilisées pour signaler certains équipements introuvables, techniciens indisponibles et interventions invalides.
