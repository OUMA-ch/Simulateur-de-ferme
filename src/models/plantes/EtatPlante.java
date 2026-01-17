package models.plantes;

public class EtatPlante {
    private String description;
    private int niveauHydratation;
    private int niveauNutrition;
    private int niveauSante;

    // Constructeures
    public EtatPlante() {
        this.description = "";
        this.niveauHydratation = 0;
        this.niveauNutrition = 0;
        this.niveauSante = 0;
    }

    public EtatPlante(String description) {
        this.description = description;
        this.niveauHydratation = 0;
        this.niveauNutrition = 0;
        this.niveauSante = 0;
    }

    public EtatPlante(int niveauHydratation, int niveauNutrition, int niveauSante) {
        this.description = "";
        this.niveauHydratation = niveauHydratation;
        this.niveauNutrition = niveauNutrition;
        this.niveauSante = niveauSante;
    }

    public EtatPlante(String description, int niveauHydratation, int niveauNutrition, int niveauSante) {
        this.description = description;
        this.niveauHydratation = niveauHydratation;
        this.niveauNutrition = niveauNutrition;
        this.niveauSante = niveauSante;
    }

    // Getters
    public String getDescription() {
        return description;
    }

    public int getNiveauHydratation() {
        return niveauHydratation;
    }

    public int getNiveauNutrition() {
        return niveauNutrition;
    }

    public int getNiveauSante() {
        return niveauSante;
    }

    // Setters
    public void setDescription(String description) {
        this.description = description;
    }

    public void setNiveauHydratation(int niveauHydratation) {
        this.niveauHydratation = niveauHydratation;
    }

    public void setNiveauNutrition(int niveauNutrition) {
        this.niveauNutrition = niveauNutrition;
    }

    public void setNiveauSante(int niveauSante) {
        this.niveauSante = niveauSante;
    }

    @Override
    public String toString() {
        return "EtatPlante{" +
                "description='" + description + '\'' +
                ", niveauHydratation=" + niveauHydratation +
                ", niveauNutrition=" + niveauNutrition +
                ", niveauSante=" + niveauSante +
                '}';
    }
}
