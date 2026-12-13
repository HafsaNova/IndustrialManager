public class Robot extends Equipement implements Maintenable {
    private int nombreAxes, nombreCycles, heuresFonctionnement;
    private double puissance;
    private int cyclesDepuisMaintenance;

    public Robot(String nom, String fabricant, int annee, double prix, String etat,
                 FicheTechnique fiche, int axes, int cycles, int heures, double puissance) {
        super(nom, fabricant, annee, prix, etat, fiche);
        if (axes < 0 || cycles < 0 || heures < 0 || puissance < 0) throw new IllegalArgumentException("Valeurs négatives interdites.");
        this.nombreAxes = axes; this.nombreCycles = cycles; this.heuresFonctionnement = heures;
        this.puissance = puissance; this.cyclesDepuisMaintenance = cycles;
    }
    public int getNombreCycles() { return nombreCycles; }
    public int getNombreAxes() { return nombreAxes; }
    public int getHeuresFonctionnement() { return heuresFonctionnement; }
    public double getPuissance() { return puissance; }
    @Override public double calculerCoutMaintenance() { return 800 + 0.05 * nombreCycles; }
    @Override public double calculerConsommation() { return puissance * heuresFonctionnement; }
    @Override public boolean necessiteMaintenance() { return getEtat().equals(EN_PANNE) || cyclesDepuisMaintenance >= 5000; }
    @Override public void effectuerMaintenance() { cyclesDepuisMaintenance = 0; changerEtat(OPERATIONNEL); }
    @Override public String afficherDetails() {
        return super.afficherDetails() + "\n  Axes=" + nombreAxes + ", cycles=" + nombreCycles +
               ", heures=" + heuresFonctionnement + ", puissance=" + puissance + " kW";
    }
}
