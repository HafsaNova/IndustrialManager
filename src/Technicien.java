public class Technicien {
    private String matricule, nom, specialite;
    private double tarifHoraire;
    private boolean disponible;

    public Technicien(String matricule, String nom, String specialite, double tarifHoraire) {
        if (matricule == null || matricule.isBlank() || nom == null || nom.isBlank()) throw new IllegalArgumentException("Matricule et nom obligatoires.");
        if (tarifHoraire < 0) throw new IllegalArgumentException("Tarif négatif interdit.");
        String s = specialite == null ? "" : specialite.trim().toLowerCase();
        if (!s.equals("mécanique") && !s.equals("robotique") && !s.equals("électronique"))
            throw new IllegalArgumentException("Spécialités : mécanique, robotique, électronique.");
        this.matricule = matricule.trim(); this.nom = nom.trim(); this.specialite = s;
        this.tarifHoraire = tarifHoraire; this.disponible = true;
    }
    public String getMatricule() { return matricule; }
    public String getNom() { return nom; }
    public String getSpecialite() { return specialite; }
    public double getTarifHoraire() { return tarifHoraire; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean v) { disponible = v; }
    @Override public String toString() {
        return matricule + " | " + nom + " | " + specialite + " | " + tarifHoraire + " DH/h | " + (disponible ? "Disponible" : "Indisponible");
    }
}
