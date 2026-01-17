package models.animaux;
public class Vache extends Animal {
    // Attributs spécifiques à la vache
    private String couleur;
    private int productionLait; // Production de lait en litres par jour
    // Constructeur
    public Vache(String nom, int age, String couleur, int productionLait) {
        super(nom, age);
        this.couleur = couleur;
        this.productionLait = productionLait;
    }
    // Implémentation de la méthode afficherDetails pour la vache
    @Override
    public void afficherDetails() {
        System.out.println("Nom: " + getNom() + ", Type: " + getAge() + ", Couleur: " + couleur
                + ", Production de lait: " + productionLait + " litres par jour");
    }
    @Override
    public void produire() {
        System.out.println("La vache produit du lait !");
    }
    @Override
    public void manger() {
        System.out.println("La vache mange de l'herbe.");
    }
    @Override
    public String toString() {
        return "Vache { " +
                "Nom = '" + getNom() + '\'' +
                ", Âge = " + getAge() + " ans" +
                ", Nombre d'œufs par semaine = " + this.couleur +
                ", Production Lait = '" + this.productionLait + '\'' +
                " }";
    }

}