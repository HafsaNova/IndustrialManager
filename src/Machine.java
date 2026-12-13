public class Machine extends Equipement implements Maintenable {
    private double puissance;
    private int heuresFonctionnement, capaciteProduction;
    private int heuresDepuisMaintenance;

    public Machine(String nom, String fabricant, int annee, double prix, String etat,
                   FicheTechnique fiche, double puissance, int heures, int capacite) {
        super(nom, fabricant, annee, prix, etat, fiche);
        if (puissance < 0 || heures < 0 || capacite < 0) throw new IllegalArgumentException("Valeurs négatives interdites.");
        this.puissance = puissance; this.heuresFonctionnement = heures;
        this.capaciteProduction = capacite; this.heuresDepuisMaintenance = heures;
    }
    public double getPuissance() { return puissance; }
    public int getHeuresFonctionnement() { return heuresFonctionnement; }
    public int getCapaciteProduction() { return capaciteProduction; }
    @Override public double calculerCoutMaintenance() { return 500 + 0.15 * heuresFonctionnement; }
    @Override public double calculerConsommation() { return puissance * heuresFonctionnement; }
    @Override public boolean necessiteMaintenance() { return getEtat().equals(EN_PANNE) || heuresDepuisMaintenance >= 1000; }
    @Override public void effectuerMaintenance() {
        heuresDepuisMaintenance = 0; changerEtat(OPERATIONNEL);
    }
    @Override public String afficherDetails() {
        return super.afficherDetails() + "\n  Puissance=" + puissance + " kW, heures=" +
               heuresFonctionnement + ", capacité=" + capaciteProduction + " unités";
    }
}
