public class Intervention {
    private static int prochainId = 1;
    private final int idIntervention;
    private final Equipement equipement;
    private final Technicien technicien;
    private final String description;
    private final double duree;
    private final double coutMaintenanceEstime;
    private double coutDefinitif;
    private String statut;

    public Intervention(Equipement equipement, Technicien technicien, String description, double duree) {
        if (equipement == null || technicien == null) throw new IllegalArgumentException("Équipement et technicien obligatoires.");
        if (duree <= 0) throw new IllegalArgumentException("La durée doit être positive.");
        this.idIntervention = prochainId++; this.equipement = equipement; this.technicien = technicien;
        this.description = description; this.duree = duree;
        this.coutMaintenanceEstime = equipement.calculerCoutMaintenance();
        this.coutDefinitif = coutMaintenanceEstime + duree * technicien.getTarifHoraire();
        this.statut = "EN_COURS";
    }
    public int getIdIntervention() { return idIntervention; }
    public Equipement getEquipement() { return equipement; }
    public Technicien getTechnicien() { return technicien; }
    public String getStatut() { return statut; }
    public double getCoutDefinitif() { return coutDefinitif; }
    public boolean estEnCours() { return statut.equals("EN_COURS"); }
    public void terminer() {
        if (!estEnCours()) throw new IllegalStateException("Cette intervention est déjà terminée.");
        coutDefinitif = coutMaintenanceEstime + duree * technicien.getTarifHoraire();
        statut = "TERMINEE";
    }
    @Override public String toString() {
        return "Intervention #" + idIntervention + " | " + equipement.getNom() + " | technicien=" +
               technicien.getNom() + " | " + description + " | " + duree + " h | " + statut +
               (statut.equals("TERMINEE") ? String.format(java.util.Locale.FRANCE, " | coût=%.2f DH", coutDefinitif) : "");
    }
}
