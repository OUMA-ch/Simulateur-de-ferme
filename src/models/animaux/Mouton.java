package models.animaux;
public class Mouton extends Animal{
 // Attributs spécifiques au mouton
    private String typeLaine;
    private int poids; // Poids en kilogrammes:
    // Constructeur
    public Mouton(String nom, int age, String typeLaine, int poids) {
        super(nom, age);
        this.typeLaine = typeLaine;
        this.poids = poids;
    }
    // Implémentation de la méthode afficherDetails pour le mouton:
    @Override
    public void afficherDetails() {
        System.out.println("Nom: " + getNom() + ", Type: " + getAge() + ", Type de laine: " + typeLaine + ", Poids: " + poids + " kg");
    }
   // Implémentation de la méthode manger pour le mouton:
     @Override
    public void produire() {
        System.out.println("Le mouton pond le laine !");
    }
    @Override
    public void manger() {
        System.out.println("le mouton mange de l'herbe.");
    }
    @Override
    public String toString() {
        return "Mouton { " +
            "Nom = '" + getNom() + '\'' +
            ", Âge = " + getAge() + " ans" +
            ", Type de laine = '" + typeLaine + '\'' +
            ", Poids = " + poids + " kg" +
            " }";
    }

}