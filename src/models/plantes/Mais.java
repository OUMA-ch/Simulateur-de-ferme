package models.plantes;
public class Mais extends Plante {
    private int nombreEpis; // Nombre d'épis produits

    // Constructeur
    public Mais(String nomPlante, String couleur, 
    EtatPlante etatPlante, int agePlante, int nombreEpis) {
        super(nomPlante, couleur, etatPlante, agePlante);
        this.nombreEpis = nombreEpis;
    }

    public int getNombreEpis() {
        return nombreEpis;
    }

    public void setNombreEpis(int nombreEpis) {
        this.nombreEpis = nombreEpis;
    }

    @Override
    public void afficherInfo() {
        System.out.println("Nom de plante : " + getNomPlante()
                + ", couleur:" + getCouleur()
                + ", etat de plante :" + getEtatPlante()
                + ", age de plante :" + getAgePlante()
                + " et nombreEpis" + getNombreEpis());
    }

    @Override
    public void pousser() {
        System.out.println("Le Mais pousse !");
    }
}