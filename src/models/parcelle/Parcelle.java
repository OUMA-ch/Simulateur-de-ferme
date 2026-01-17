package models.parcelle;
import models.plantes.Plante;

public class Parcelle {
    private String etat;
    private Plante plante;

    // Constructeur par défaut
    public Parcelle() {
        this.etat = "Libre";
        this.plante = null;
    }

    // Constructeur paramétré
    public Parcelle(String etat, Plante plante) {
        this.etat = etat;
        this.plante = plante;
    }

    // Constructeur de copie
    public Parcelle(Parcelle autre) {
        this.etat = autre.etat;
        this.plante = autre.plante;
    }

    public String getEtat() {
        return etat;
    }
    public void setEtat(String etat) {
        this.etat = etat;
    }
    public Plante getPlante() {
        return plante;
    }
    public void setPlante(Plante plante) {
        this.plante = plante;
    }
    public void planter(Plante plante) {
        if ("Libre".equals(etat)) {
            this.plante = plante;
            this.etat = "Cultivée";
            System.out.println(plante.getNomPlante() + " planté(e) sur la parcelle.");
        } else {
            System.out.println("La parcelle n'est pas libre pour planter.");
        }
    }
    @Override
    public String toString() {
        if (plante == null) {
            return "Parcelle [État: " + etat + ", Aucune plante cultivée]";
        } else {
            return "Parcelle [État: " + etat + ", Plante: " + plante.getNomPlante() + "]";
        }
    }
}