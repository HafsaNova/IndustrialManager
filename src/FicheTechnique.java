public class FicheTechnique {
    private String numeroSerie, modele, paysFabrication;
    private double tension;
    private int dureeGarantie;

    public FicheTechnique() { this("NON-RENSEIGNE", "Standard", "Inconnu", 0, 0); }
    public FicheTechnique(String numeroSerie, String modele, String paysFabrication,
                          double tension, int dureeGarantie) {
        this.numeroSerie = numeroSerie; this.modele = modele;
        this.paysFabrication = paysFabrication; this.tension = Math.max(0, tension);
        this.dureeGarantie = Math.max(0, dureeGarantie);
    }
    public String getNumeroSerie() { return numeroSerie; }
    public String getModele() { return modele; }
    public String getPaysFabrication() { return paysFabrication; }
    public double getTension() { return tension; }
    public int getDureeGarantie() { return dureeGarantie; }
    @Override public String toString() {
        return "Fiche technique : série=" + numeroSerie + ", modèle=" + modele +
               ", pays=" + paysFabrication + ", tension=" + tension +
               " V, garantie=" + dureeGarantie + " mois";
    }
}
