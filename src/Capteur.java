import java.util.Arrays;

public class Capteur extends Equipement implements Diagnostiquable {
    private String typeMesure;
    private double[] mesures;
    private double seuilAlerte, puissance;
    private int heuresFonctionnement;

    public Capteur(String nom, String fabricant, int annee, double prix, String etat,
                   FicheTechnique fiche, String typeMesure, double[] mesures,
                   double seuilAlerte, double puissance, int heures) {
        super(nom, fabricant, annee, prix, etat, fiche);
        if (seuilAlerte < 0 || puissance < 0 || heures < 0) throw new IllegalArgumentException("Valeurs négatives interdites.");
        this.typeMesure = typeMesure; this.mesures = mesures == null ? new double[0] : mesures.clone();
        this.seuilAlerte = seuilAlerte; this.puissance = puissance; this.heuresFonctionnement = heures;
    }
    public double[] getMesures() { return mesures.clone(); }
    public double getSeuilAlerte() { return seuilAlerte; }
    public String getTypeMesure() { return typeMesure; }
    public int getHeuresFonctionnement() { return heuresFonctionnement; }
    public double getPuissance() { return puissance; }
    public double moyenne() { return mesures.length == 0 ? 0 : Arrays.stream(mesures).average().orElse(0); }
    public double minimum() { return Arrays.stream(mesures).min().orElse(0); }
    public double maximum() { return Arrays.stream(mesures).max().orElse(0); }
    public long nombreDepassements() { return Arrays.stream(mesures).filter(v -> v > seuilAlerte).count(); }
    @Override public boolean detecterAnomalie() { return nombreDepassements() > 0; }
    @Override public void afficherDiagnostic() {
        System.out.println("Diagnostic " + getNom() + " (" + typeMesure + ")");
        if (mesures.length == 0) { System.out.println("Aucune mesure disponible."); return; }
        System.out.printf(java.util.Locale.FRANCE, "Moyenne=%.2f | Min=%.2f | Max=%.2f | Dépassements=%d | Seuil=%.2f%n",
                moyenne(), minimum(), maximum(), nombreDepassements(), seuilAlerte);
        System.out.println(detecterAnomalie() ? "ANOMALIE détectée." : "Aucune anomalie.");
    }
    @Override public double calculerCoutMaintenance() { return 150; }
    @Override public double calculerConsommation() { return puissance * heuresFonctionnement; }
    @Override public String afficherDetails() {
        return super.afficherDetails() + "\n  Mesure=" + typeMesure + ", valeurs=" +
               Arrays.toString(mesures) + ", seuil=" + seuilAlerte;
    }
}
