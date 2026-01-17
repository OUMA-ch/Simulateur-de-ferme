package models.animaux;
public class Poule extends Animal {
    // Attributs spécifiques au poulet
    private int nombreOeufsParSemaine;
    private String race;
    // Constructeur
    public Poule(String nom, int age, int nombreOeufsParSemaine, String race) {
        super(nom, age);
        this.nombreOeufsParSemaine = nombreOeufsParSemaine;
        this.race = race;
    }
    // Implémentation de la méthode afficherDetails pour le poulet
    @Override
    public void afficherDetails() {
        System.out.println("Nom: " + getNom() + ", Age: " + getAge() + ", Nombre d'œufs par semaine: "
                + nombreOeufsParSemaine + ", Race: " + race);
    }
    @Override
    public void produire() {
        System.out.println("La poule pond un œuf !");
    }
    @Override
    public void manger() {
        System.out.println("La poule picore des grains.");
    }
    @Override
    public String toString() {
        return "Poule { " +
                "Nom = '" + getNom() + '\'' +
                ", Âge = " + getAge() + " ans" +
                ", Nombre d'œufs par semaine = " + nombreOeufsParSemaine +
                ", Race = '" + race + '\'' +
                " }";
    }

}