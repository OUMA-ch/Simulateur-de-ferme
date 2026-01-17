package models.plantes;

public class Ble extends Plante {
    private int nombreDeFeuilles;
    private double hauteurMaximale;
    public Ble() {
        this.nombreDeFeuilles = 0;
        this.hauteurMaximale = 0.0;
    }
    public Ble(String nomPlante, String couleur, 
    EtatPlante etatPlante, int agePlante,
    int nombreDeFeuilles, double hauteurMaximale) {
        super( nomPlante,couleur, etatPlante, agePlante);
        this.nombreDeFeuilles = nombreDeFeuilles;
        this.hauteurMaximale = hauteurMaximale;}
    // Setters
    public void setNombreDeFeuilles(int nombreDeFeuilles) {
        this.nombreDeFeuilles = nombreDeFeuilles;
    }
    public void setHauteurMaximale(double hauteurMaximale) {
        this.hauteurMaximale = hauteurMaximale;
    }
    // Getters
    public int getNombreDeFeuilles() {
        return this.nombreDeFeuilles;
    }
    public double getHauteurMaximale() {
        return this.hauteurMaximale;
    }
    @Override
    public void afficherInfo(){
        System.out.println("Nom de plante : "+getNomPlante()
        +", couleur:"+getCouleur()
        +", etat de plante :"+getEtatPlante()
        +", age de plante : "+getAgePlante()
        +", nombre de Feuilles :"+getNombreDeFeuilles()
        +" et hauteur Maximale :"+getHauteurMaximale());
    }
    @Override
    public void pousser() {
        System.out.println("Le blé pousse !");
    }
}
