import java.util.Locale;

public abstract class Equipement {
    public static final String OPERATIONNEL = "OPERATIONNEL";
    public static final String EN_PANNE = "EN_PANNE";
    public static final String EN_MAINTENANCE = "EN_MAINTENANCE";
    private static int prochainId = 1;

    private final int id;
    private String nom, fabricant, etat;
    private int anneeInstallation;
    private double prixAchat;
    private FicheTechnique ficheTechnique;

    public Equipement() {
        this("Equipement sans nom", "Inconnu", 2026, 0,
             OPERATIONNEL, new FicheTechnique());
    }
    public Equipement(String nom, String fabricant, int anneeInstallation,
                      double prixAchat, String etat, FicheTechnique ficheTechnique) {
        this.id = prochainId++;
        setNom(nom); setFabricant(fabricant);
        setAnneeInstallation(anneeInstallation); setPrixAchat(prixAchat);
        changerEtat(etat);
        this.ficheTechnique = ficheTechnique == null ? new FicheTechnique() : ficheTechnique;
    }
    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getFabricant() { return fabricant; }
    public int getAnneeInstallation() { return anneeInstallation; }
    public double getPrixAchat() { return prixAchat; }
    public String getEtat() { return etat; }
    public FicheTechnique getFicheTechnique() { return ficheTechnique; }
    public void setNom(String v) { if (v == null || v.isBlank()) throw new IllegalArgumentException("Nom obligatoire."); nom = v.trim(); }
    public void setFabricant(String v) { fabricant = (v == null || v.isBlank()) ? "Inconnu" : v.trim(); }
    public void setAnneeInstallation(int v) { if (v < 1900 || v > 2100) throw new IllegalArgumentException("Année invalide."); anneeInstallation = v; }
    public void setPrixAchat(double v) { if (v < 0) throw new IllegalArgumentException("Le prix ne peut pas être négatif."); prixAchat = v; }
    public void setFicheTechnique(FicheTechnique v) { ficheTechnique = v == null ? new FicheTechnique() : v; }
    public void changerEtat(String v) {
        if (v == null) throw new IllegalArgumentException("État invalide.");
        String s = v.trim().toUpperCase(Locale.ROOT);
        if (!s.equals(OPERATIONNEL) && !s.equals(EN_PANNE) && !s.equals(EN_MAINTENANCE))
            throw new IllegalArgumentException("États autorisés : OPERATIONNEL, EN_PANNE, EN_MAINTENANCE.");
        etat = s;
    }
    public abstract double calculerCoutMaintenance();
    public abstract double calculerConsommation();
    public String afficherDetails() {
        return toString() + "\n  " + ficheTechnique;
    }
    @Override public String toString() {
        return "[" + id + "] " + nom + " | " + getClass().getSimpleName() +
               " | fabricant=" + fabricant + " | année=" + anneeInstallation +
               " | prix=" + String.format(Locale.FRANCE, "%.2f DH", prixAchat) +
               " | état=" + etat;
    }
}
