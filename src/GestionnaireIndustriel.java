import java.util.*;
import java.io.*;

public class GestionnaireIndustriel {
    private final ArrayList<Equipement> equipements = new ArrayList<>();
    private final ArrayList<Technicien> techniciens = new ArrayList<>();
    private final ArrayList<Intervention> interventions = new ArrayList<>();

    public List<Equipement> getEquipements() { return Collections.unmodifiableList(equipements); }
    public List<Technicien> getTechniciens() { return Collections.unmodifiableList(techniciens); }
    public List<Intervention> getInterventions() { return Collections.unmodifiableList(interventions); }
    public void ajouterEquipement(Equipement e) { if (e == null) throw new IllegalArgumentException("Équipement invalide."); equipements.add(e); }
    public void ajouterTechnicien(Technicien t) {
        if (rechercherTechnicien(t.getMatricule()) != null) throw new IllegalArgumentException("Matricule déjà utilisé.");
        techniciens.add(t);
    }
    public Equipement rechercherEquipement(int id) { return equipements.stream().filter(e -> e.getId() == id).findFirst().orElse(null); }
    public Equipement rechercherEquipement(String nom) {
        return equipements.stream().filter(e -> e.getNom().equalsIgnoreCase(nom)).findFirst().orElse(null);
    }
    public Technicien rechercherTechnicien(String matricule) {
        return techniciens.stream().filter(t -> t.getMatricule().equalsIgnoreCase(matricule)).findFirst().orElse(null);
    }
    public void supprimerEquipement(int id) {
        Equipement e = rechercherEquipement(id);
        if (e == null) throw new IllegalArgumentException("Équipement introuvable.");
        if (interventions.stream().anyMatch(i -> i.getEquipement() == e))
            throw new IllegalStateException("Suppression refusée : équipement associé à une intervention.");
        equipements.remove(e);
    }
    public void modifierEtat(int id, String etat) {
        Equipement e = rechercherEquipement(id);
        if (e == null) throw new IllegalArgumentException("Équipement introuvable.");
        if (interventions.stream().anyMatch(i -> i.estEnCours() && i.getEquipement() == e))
            throw new IllegalStateException("Modification refusée : intervention en cours.");
        e.changerEtat(etat);
    }
    public List<Equipement> filtrerParEtat(String etat) {
        ArrayList<Equipement> r = new ArrayList<>();
        for (Equipement e : equipements) if (e.getEtat().equalsIgnoreCase(etat)) r.add(e);
        return r;
    }
    public List<Equipement> maintenancesNecessaires() {
        ArrayList<Equipement> r = new ArrayList<>();
        for (Equipement e : equipements) if (e instanceof Maintenable m && m.necessiteMaintenance()) r.add(e);
        return r;
    }
    public void creerIntervention(int idEquipement, String matricule, String description, double duree) {
        Equipement e = rechercherEquipement(idEquipement);
        Technicien t = rechercherTechnicien(matricule);
        if (e == null) throw new IllegalArgumentException("Équipement inexistant.");
        if (t == null) throw new IllegalArgumentException("Technicien inexistant.");
        if (!t.isDisponible()) throw new IllegalStateException("Refus : technicien indisponible.");
        if (e.getEtat().equals(Equipement.EN_MAINTENANCE)) throw new IllegalStateException("Équipement déjà en maintenance.");
        if (interventions.stream().anyMatch(i -> i.estEnCours() && i.getEquipement() == e))
            throw new IllegalStateException("Une intervention est déjà en cours sur cet équipement.");
        String attendue = e instanceof Machine ? "mécanique" : e instanceof Robot ? "robotique" : "électronique";
        if (!t.getSpecialite().equals(attendue)) throw new IllegalStateException("Spécialité incompatible : " + attendue + " requise.");
        Intervention i = new Intervention(e, t, description, duree);
        interventions.add(i); t.setDisponible(false); e.changerEtat(Equipement.EN_MAINTENANCE);
    }
    public void terminerIntervention(int id) {
        Intervention i = interventions.stream().filter(x -> x.getIdIntervention() == id).findFirst().orElse(null);
        if (i == null) throw new IllegalArgumentException("Intervention introuvable.");
        if (!i.estEnCours()) throw new IllegalStateException("Intervention déjà terminée.");
        i.terminer(); i.getTechnicien().setDisponible(true);
        if (i.getEquipement() instanceof Maintenable m) m.effectuerMaintenance();
        else i.getEquipement().changerEtat(Equipement.OPERATIONNEL);
    }
    public void afficherDiagnostics() {
        for (Equipement e : equipements) if (e instanceof Diagnostiquable d) d.afficherDiagnostic();
    }
    public void afficherTableauDeBord() {
        int total = equipements.size(), op = 0, machines = 0, robots = 0, capteurs = 0;
        double valeur = 0, maintenance = 0, conso = 0, coutTermine = 0;
        Equipement max = null;
        for (Equipement e : equipements) {
            if (e.getEtat().equals(Equipement.OPERATIONNEL)) op++;
            if (e instanceof Machine) machines++; else if (e instanceof Robot) robots++; else if (e instanceof Capteur) capteurs++;
            valeur += e.getPrixAchat(); maintenance += e.calculerCoutMaintenance(); conso += e.calculerConsommation();
            if (max == null || e.calculerCoutMaintenance() > max.calculerCoutMaintenance()) max = e;
        }
        for (Intervention i : interventions) if (!i.estEnCours()) coutTermine += i.getCoutDefinitif();
        System.out.println("\n========== TABLEAU DE BORD ==========");
        System.out.println("Équipements : " + total + " (Machines=" + machines + ", Robots=" + robots + ", Capteurs=" + capteurs + ")");
        System.out.printf(Locale.FRANCE, "États : opérationnels=%d, en panne=%d, en maintenance=%d%n",
                op, filtrerParEtat(Equipement.EN_PANNE).size(), filtrerParEtat(Equipement.EN_MAINTENANCE).size());
        System.out.printf(Locale.FRANCE, "Disponibilité : %.2f %%\n", total == 0 ? 0 : 100.0 * op / total);
        System.out.printf(Locale.FRANCE, "Valeur du parc : %.2f DH%nCoût estimé maintenance : %.2f DH%nConsommation : %.2f kWh%nCoût interventions terminées : %.2f DH%n",
                valeur, maintenance, conso, coutTermine);
        System.out.println("Maintenance estimée la plus élevée : " + (max == null ? "Aucun équipement" : max.getNom() + " (" + String.format(Locale.FRANCE, "%.2f DH", max.calculerCoutMaintenance()) + ")"));
    }
    public void trierParCoutMaintenance() {
        equipements.sort(Comparator.comparingDouble(Equipement::calculerCoutMaintenance).reversed());
    }
    public void sauvegarderCSV(String chemin) throws IOException {
        try (PrintWriter out = new PrintWriter(new FileWriter(chemin))) {
            out.println("id;nom;type;fabricant;annee;prix;etat;coutMaintenance;consommation");
            for (Equipement e : equipements)
                out.printf(Locale.US, "%d;%s;%s;%s;%d;%.2f;%s;%.2f;%.2f%n",
                    e.getId(), e.getNom().replace(";", ","), e.getClass().getSimpleName(),
                    e.getFabricant().replace(";", ","), e.getAnneeInstallation(), e.getPrixAchat(),
                    e.getEtat(), e.calculerCoutMaintenance(), e.calculerConsommation());
        }
    }

    public void sauvegarderCSVComplet(String chemin) throws IOException {
        try (PrintWriter out = new PrintWriter(new java.io.OutputStreamWriter(new java.io.FileOutputStream(chemin), java.nio.charset.StandardCharsets.UTF_8))) {
            out.println("type;nom;fabricant;annee;prix;etat;serie;modele;pays;tension;garantie;puissance;heures;capacite;axes;cycles;typeMesure;mesures;seuil");
            for (Equipement e : equipements) {
                FicheTechnique f = e.getFicheTechnique();
                String type = e instanceof Machine ? "MACHINE" : e instanceof Robot ? "ROBOT" : "CAPTEUR";
                String puissance="0", heures="0", capacite="0", axes="0", cycles="0", mesure="", mesures="", seuil="0";
                if (e instanceof Machine m) { puissance=""+m.getPuissance(); heures=""+m.getHeuresFonctionnement(); capacite=""+m.getCapaciteProduction(); }
                else if (e instanceof Robot r) { puissance=""+r.getPuissance(); heures=""+r.getHeuresFonctionnement(); axes=""+r.getNombreAxes(); cycles=""+r.getNombreCycles(); }
                else if (e instanceof Capteur c) { mesure=c.getTypeMesure(); puissance=""+c.getPuissance(); heures=""+c.getHeuresFonctionnement(); seuil=""+c.getSeuilAlerte(); mesures=java.util.Arrays.stream(c.getMesures()).mapToObj(Double::toString).collect(java.util.stream.Collectors.joining(",")); }
                String[] a={type,e.getNom(),e.getFabricant(),""+e.getAnneeInstallation(),""+e.getPrixAchat(),e.getEtat(),f.getNumeroSerie(),f.getModele(),f.getPaysFabrication(),""+f.getTension(),""+f.getDureeGarantie(),puissance,heures,capacite,axes,cycles,mesure,mesures,seuil};
                out.println(java.util.Arrays.stream(a).map(x->x.replace(";",",").replace("\n"," ")).collect(java.util.stream.Collectors.joining(";")));
            }
        }
    }
    public int chargerCSV(String chemin) throws IOException {
        int count=0;
        equipements.clear(); // Le chargement remplace le parc courant par celui du fichier.
        try (BufferedReader br = new BufferedReader(new java.io.InputStreamReader(new java.io.FileInputStream(chemin), java.nio.charset.StandardCharsets.UTF_8))) {
            if (br.readLine()==null) throw new IOException("Fichier CSV vide.");
            String line; int no=1;
            while ((line=br.readLine())!=null) { no++; if(line.isBlank()) continue; String[] v=line.split(";",-1);
                try {
                    if(v.length!=19) throw new IllegalArgumentException("19 colonnes attendues");
                    FicheTechnique ft=new FicheTechnique(v[6],v[7],v[8],Double.parseDouble(v[9]),Integer.parseInt(v[10]));
                    Equipement e;
                    switch(v[0]) {
                      case "MACHINE" -> e=new Machine(v[1],v[2],Integer.parseInt(v[3]),Double.parseDouble(v[4]),v[5],ft,Double.parseDouble(v[11]),Integer.parseInt(v[12]),Integer.parseInt(v[13]));
                      case "ROBOT" -> e=new Robot(v[1],v[2],Integer.parseInt(v[3]),Double.parseDouble(v[4]),v[5],ft,Integer.parseInt(v[14]),Integer.parseInt(v[15]),Integer.parseInt(v[12]),Double.parseDouble(v[11]));
                      case "CAPTEUR" -> { double[] ms=v[17].isBlank()?new double[0]:java.util.Arrays.stream(v[17].split(",")).mapToDouble(Double::parseDouble).toArray(); e=new Capteur(v[1],v[2],Integer.parseInt(v[3]),Double.parseDouble(v[4]),v[5],ft,v[16],ms,Double.parseDouble(v[18]),Double.parseDouble(v[11]),Integer.parseInt(v[12])); }
                      default -> throw new IllegalArgumentException("Type inconnu: "+v[0]);
                    }
                    ajouterEquipement(e); count++;
                } catch(RuntimeException ex) { throw new IOException("Erreur ligne "+no+" : "+ex.getMessage(),ex); }
            }
        }
        return count;
    }
    public void exporterRapport(String chemin) throws IOException {
        try (PrintWriter out = new PrintWriter(new java.io.OutputStreamWriter(new java.io.FileOutputStream(chemin), java.nio.charset.StandardCharsets.UTF_8))) {
            int total=equipements.size(), op=0, machines=0, robots=0, capteurs=0; double valeur=0, cout=0, conso=0, historique=0;
            for(Equipement e:equipements) { if(e.getEtat().equals(Equipement.OPERATIONNEL))op++; if(e instanceof Machine)machines++; else if(e instanceof Robot)robots++; else if(e instanceof Capteur)capteurs++; valeur+=e.getPrixAchat(); cout+=e.calculerCoutMaintenance(); conso+=e.calculerConsommation(); }
            for(Intervention i:interventions) if(!i.estEnCours()) historique+=i.getCoutDefinitif();
            out.println("RAPPORT INDUSTRIEL - INDUSTRIAL MANAGER\n===============================");
            out.println("Total équipements : "+total+" | Machines : "+machines+" | Robots : "+robots+" | Capteurs : "+capteurs);
            out.printf(Locale.FRANCE,"Disponibilité : %.2f %%\n",total==0?0:100.0*op/total);
            out.printf(Locale.FRANCE,"Valeur du parc : %.2f DH\nMaintenance estimée : %.2f DH\nConsommation : %.2f kWh\nInterventions terminées : %.2f DH\n",valeur,cout,conso,historique);
            out.println("\nDETAIL DES EQUIPEMENTS"); for(Equipement e:equipements) out.println(e.afficherDetails()+" | Coût estimé : "+e.calculerCoutMaintenance()+" DH");
            out.println("\nHISTORIQUE DES INTERVENTIONS"); for(Intervention i:interventions) out.println(i);
        }
    }
}
