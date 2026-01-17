package models.plantes;

public abstract class Plante {
    // les attributs de Plante
    private String nomPlante;
    private String couleur; // couleur principale de plante
    private EtatPlante etatPlante; // l'etat de plante (est une class contient)
    private int agePlante; // l'age de la plante en jours

    // Construtres
    public Plante() {
        this.nomPlante = "";
        this.couleur = "";
        this.etatPlante = new EtatPlante();
        this.agePlante = 0;
    }

    public Plante(String nomPlante, String couleur, EtatPlante etatPlante, int agePlante) {
        this.nomPlante = nomPlante;
        this.couleur = couleur;
        this.etatPlante = etatPlante;
        this.agePlante = agePlante;
    }

    // Setters
    public void setNomPlante(String nomPlante) {
        this.nomPlante = nomPlante;
    }

    public void setCouleur(String couleur) {
        this.couleur = couleur;
    }

    public void setEtatPlante(EtatPlante etatPlante) {
        this.etatPlante = etatPlante;
    }
    public void setAgePlante(int agePlante) {
        this.agePlante = agePlante;
    }
    // Getters
    public String getNomPlante() {
        return this.nomPlante;
    }
    public String getCouleur() {
        return this.couleur;
    }
    public EtatPlante getEtatPlante() {
        return this.etatPlante;
    }
    public int getAgePlante() {
        return this.agePlante;
    }
    // méthode afficherInfo:
    public abstract void afficherInfo();

    public abstract void pousser();

    @Override
    public String toString() {
        return "Plante { " +
                "Nom = '" + nomPlante + '\'' +
                ", Couleur = '" + couleur + '\'' +
                ", État = " + (etatPlante != null ? etatPlante.toString() : "null") +
                ", Âge = " + agePlante + " jours" +
                " }";
    }

}
