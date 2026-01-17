package models.animaux;

public abstract class Animal {
    private String nom;
    private int age;// par année
    // Constercteur par defaut:

    public Animal() {
        this.nom = "";
        this.age = 0;
    }
    // Constercteur paramétré:
    public Animal(String nom, int age) {
        this.nom = nom;
        this.age = age;
    }
    // Setters
    public void setNom(String nom) {
        this.nom = nom;
    }
    public void setAge(int age) {
        this.age = age;
    }
    // Getters
    public String getNom() {
        return this.nom;
    }
    public int getAge() {
        return this.age;
    }
    // méthode afficherDetails:
    public abstract void afficherDetails();

    public abstract void manger();

    public abstract void produire();

    @Override
    public String toString() {
        return "Animal { " +
                "Nom = '" + nom + '\'' +
                ", Âge = " + age + " ans" +
                " }";
    }
}