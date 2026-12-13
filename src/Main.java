import java.util.*;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final GestionnaireIndustriel gestion = new GestionnaireIndustriel();

    public static void main(String[] args) {
        initialiserDonnees();
        System.out.println("Bienvenue dans INDUSTRIAL MANAGER !");
        boolean continuer = true;
        while (continuer) {
            afficherMenu();
            int choix = lireInt("Votre choix : ");
            try {
                switch (choix) {
                    case 1 -> ajouterEquipement();
                    case 2 -> afficherEquipements(gestion.getEquipements());
                    case 3 -> rechercher();
                    case 4 -> modifierEtat();
                    case 5 -> supprimer();
                    case 6 -> filtrer();
                    case 7 -> ajouterTechnicien();
                    case 8 -> afficherTechniciensDisponibles();
                    case 9 -> creerIntervention();
                    case 10 -> terminerIntervention();
                    case 11 -> historique();
                    case 12 -> maintenances();
                    case 13 -> gestion.afficherDiagnostics();
                    case 14 -> gestion.afficherTableauDeBord();
                    case 15 -> { gestion.trierParCoutMaintenance(); System.out.println("Équipements triés par coût décroissant."); afficherEquipements(gestion.getEquipements()); }
                    case 16 -> { gestion.sauvegarderCSVComplet("equipements.csv"); System.out.println("Sauvegarde CSV créée : equipements.csv"); }
                    case 17 -> { System.out.println(gestion.chargerCSV("equipements.csv") + " équipement(s) chargé(s)."); }
                    case 18 -> { gestion.exporterRapport("Rapport_Industriel.txt"); System.out.println("Rapport créé : Rapport_Industriel.txt"); }
                    case 0 -> continuer = false;
                    default -> System.out.println("Choix invalide.");
                }
            } catch (Exception e) { System.out.println("Opération impossible : " + e.getMessage()); }
        }
        System.out.println("Au revoir !");
    }

    private static void afficherMenu() {
        System.out.println("\n========== INDUSTRIAL MANAGER ==========");
        System.out.println("1. Ajouter un équipement\n2. Afficher tous les équipements\n3. Rechercher un équipement");
        System.out.println("4. Modifier l'état d'un équipement\n5. Supprimer un équipement\n6. Filtrer par état");
        System.out.println("7. Ajouter un technicien\n8. Techniciens disponibles\n9. Créer une intervention");
        System.out.println("10. Terminer une intervention\n11. Consulter l'historique\n12. Maintenances nécessaires");
        System.out.println("13. Diagnostiquer les capteurs\n14. Tableau de bord\n15. Trier par coût de maintenance");
        System.out.println("16. Sauvegarder les équipements en CSV\n17. Charger les équipements depuis CSV\n18. Exporter un rapport industriel\n0. Quitter");
    }
    private static int lireInt(String msg) { while (true) { try { System.out.print(msg); return Integer.parseInt(sc.nextLine().trim()); } catch (Exception e) { System.out.println("Veuillez saisir un entier valide."); } } }
    private static double lireDouble(String msg) { while (true) { try { System.out.print(msg); double v = Double.parseDouble(sc.nextLine().trim().replace(',', '.')); if (v < 0) throw new NumberFormatException(); return v; } catch (Exception e) { System.out.println("Veuillez saisir un nombre positif ou nul."); } } }
    private static String lireTexte(String msg) { System.out.print(msg); return sc.nextLine().trim(); }
    private static FicheTechnique fiche(String serie) { return new FicheTechnique(serie, "Modèle industriel", "Allemagne", 400, 24); }

    private static void initialiserDonnees() {
        gestion.ajouterEquipement(new Machine("Machine CNC", "DMG MORI", 2022, 120000, Equipement.OPERATIONNEL, fiche("CNC-001"), 15, 800, 120));
        gestion.ajouterEquipement(new Machine("Presse hydraulique", "Bosch Rexroth", 2020, 85000, Equipement.EN_PANNE, fiche("PRS-002"), 22, 1500, 80));
        gestion.ajouterEquipement(new Robot("Robot ABB", "ABB", 2023, 150000, Equipement.OPERATIONNEL, fiche("ABB-003"), 6, 4200, 700, 5));
        gestion.ajouterEquipement(new Robot("Robot KUKA", "KUKA", 2021, 110000, Equipement.OPERATIONNEL, fiche("KUKA-004"), 6, 3000, 650, 4));
        gestion.ajouterEquipement(new Capteur("Capteur température", "Siemens", 2024, 2500, Equipement.OPERATIONNEL, fiche("TMP-005"), "Température (°C)", new double[]{25.4,27.8,32.1,85.6,29.3}, 70, 0.02, 400));
        gestion.ajouterEquipement(new Capteur("Capteur pression", "Siemens", 2024, 3500, Equipement.OPERATIONNEL, fiche("PRS-006"), "Pression (bar)", new double[]{2.1,2.4,2.3,2.8,2.2}, 3, 0.01, 400));
        gestion.ajouterTechnicien(new Technicien("T001", "Ahmed", "mécanique", 150));
        gestion.ajouterTechnicien(new Technicien("T002", "Sara", "robotique", 200));
        gestion.ajouterTechnicien(new Technicien("T003", "Youssef", "électronique", 120));
    }
    private static void afficherEquipements(List<Equipement> liste) {
        if (liste.isEmpty()) { System.out.println("Aucun équipement."); return; }
        for (Equipement e : liste) System.out.println(e.afficherDetails() + "\n");
    }
    private static void ajouterEquipement() {
        System.out.println("Type : 1 Machine | 2 Robot | 3 Capteur");
        int type = lireInt("Type : ");
        String nom = lireTexte("Nom : "), fabricant = lireTexte("Fabricant : ");
        int annee = lireInt("Année d'installation : "); double prix = lireDouble("Prix d'achat (DH) : ");
        String etat = lireTexte("État (OPERATIONNEL/EN_PANNE/EN_MAINTENANCE) : ");
        FicheTechnique f = new FicheTechnique(lireTexte("N° série : "), lireTexte("Modèle : "), lireTexte("Pays : "), lireDouble("Tension (V) : "), lireInt("Garantie (mois) : "));
        Equipement e;
        if (type == 1) e = new Machine(nom,fabricant,annee,prix,etat,f,lireDouble("Puissance (kW) : "),lireInt("Heures : "),lireInt("Capacité : "));
        else if (type == 2) e = new Robot(nom,fabricant,annee,prix,etat,f,lireInt("Nombre d'axes : "),lireInt("Cycles : "),lireInt("Heures : "),lireDouble("Puissance : "));
        else if (type == 3) {
            String mesure = lireTexte("Type de mesure : "); int n = lireInt("Nombre de mesures : ");
            if (n < 0 || n > 10000) throw new IllegalArgumentException("Nombre de mesures invalide.");
            double[] m = new double[n]; for (int i=0;i<n;i++) m[i]=lireDouble("Mesure "+(i+1)+" : ");
            e = new Capteur(nom,fabricant,annee,prix,etat,f,mesure,m,lireDouble("Seuil : "),lireDouble("Puissance : "),lireInt("Heures : "));
        } else throw new IllegalArgumentException("Type inconnu.");
        gestion.ajouterEquipement(e); System.out.println("Équipement ajouté avec ID " + e.getId());
    }
    private static void rechercher() {
        String mode = lireTexte("Recherche par (1) ID ou (2) nom : ");
        Equipement e = mode.equals("1") ? gestion.rechercherEquipement(lireInt("ID : ")) : gestion.rechercherEquipement(lireTexte("Nom exact : "));
        System.out.println(e == null ? "Aucun équipement trouvé." : e.afficherDetails());
    }
    private static void modifierEtat() { gestion.modifierEtat(lireInt("ID équipement : "), lireTexte("Nouvel état : ")); System.out.println("État modifié."); }
    private static void supprimer() { gestion.supprimerEquipement(lireInt("ID équipement : ")); System.out.println("Équipement supprimé."); }
    private static void filtrer() { afficherEquipements(gestion.filtrerParEtat(lireTexte("État : ").toUpperCase())); }
    private static void ajouterTechnicien() { gestion.ajouterTechnicien(new Technicien(lireTexte("Matricule : "),lireTexte("Nom : "),lireTexte("Spécialité : "),lireDouble("Tarif horaire : "))); System.out.println("Technicien ajouté."); }
    private static void afficherTechniciensDisponibles() {
        boolean found=false; for (Technicien t:gestion.getTechniciens()) if(t.isDisponible()){System.out.println(t);found=true;}
        if(!found)System.out.println("Aucun technicien disponible.");
    }
    private static void creerIntervention() { gestion.creerIntervention(lireInt("ID équipement : "),lireTexte("Matricule technicien : "),lireTexte("Description : "),lireDouble("Durée (heures) : ")); System.out.println("Intervention créée."); }
    private static void terminerIntervention() { gestion.getInterventions().forEach(System.out::println); gestion.terminerIntervention(lireInt("ID intervention à terminer : ")); System.out.println("Intervention terminée."); }
    private static void historique() { if(gestion.getInterventions().isEmpty())System.out.println("Aucune intervention."); else gestion.getInterventions().forEach(System.out::println); }
    private static void maintenances() { List<Equipement> l=gestion.maintenancesNecessaires(); if(l.isEmpty())System.out.println("Aucune maintenance nécessaire."); else l.forEach(e->System.out.println(e)); }
}
