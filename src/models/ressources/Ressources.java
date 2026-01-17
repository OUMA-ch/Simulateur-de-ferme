 package models.ressources;

 public class Ressources {
    private int eau;
    private int engrais;
    private int nourriture;

    //Constercteur par defaut:
    public Ressources() {
        this.eau = 0;
        this.engrais = 0;
        this.nourriture = 0;
    }
    //Constercteur paramétré:
    public Ressources(int eau, int engrais, int nourriture) {
        this.eau = eau;
        this.engrais = engrais;
        this.nourriture = nourriture;
    }
    //Constercteur de copie:
    public Ressources(Ressources ress)
    {this.eau=ress.eau;
    this.engrais=ress.engrais;
    this.nourriture=ress.nourriture;}

    //méthode consommer eau:
    public void consommerEau(int quantite) {
        eau = Math.max(0, eau - quantite);
    }
    //méthode consommer engrais:
    public void consommerEngrais(int quantite) {
        engrais = Math.max(0, engrais - quantite);
    }
    //méthode consommer nourritre:
    public void consommerNourriture(int quantite) {
        nourriture = Math.max(0, nourriture - quantite);
    }
    //méthode ajouter eau:
    public void ajouterEau(int quantite) {
        eau += quantite;
    }
    //méthode ajouter engrais:
    public void ajouterEngrais(int quantite) {
        engrais += quantite;
    }
    //méthode ajouter nourritre:
    public void ajouterNourriture(int quantite) {
        nourriture += quantite;
    }
    //méthode afficher etat de ressources:
    public void afficherEtat() {
        System.out.println("Ressources : Eau = " + eau 
        + ", Engrais = " + engrais + ", Nourriture = " + nourriture);
    }
    // Getters
    public int getEau() {
        return this.eau;
    }
     public int getEngrais() {
        return this.engrais;
    }
     public int getNourriture() {
        return this.nourriture;
    }
    }
   