package models.ferme;

import java.util.ArrayList;
import java.util.List;
import models.animaux.Animal;
import models.parcelle.Parcelle;
import models.plantes.Plante;
import models.ressources.Ressources;

public class Ferme {
    // Listes des animaux, des plantes, des parcelles et des ressources
    private List<Animal> animaux;
    private List<Plante> plantes;
    private List<Parcelle> parcelles;
    private Ressources ressources;

    // Constructeur
    public Ferme() {
        this.animaux = new ArrayList<>();
        this.plantes = new ArrayList<>();
        this.parcelles = new ArrayList<>();
        this.ressources = new Ressources();
    }
    // Getter et Setter pour animaux
    public List<Animal> getAnimaux() {
        return animaux;
    }
    public void setAnimaux(List<Animal> animaux) {
        this.animaux = animaux;
    }
    // Getter et Setter pour plantes
    public List<Plante> getPlantes() {
        return plantes;
    }
    public void setPlantes(List<Plante> plantes) {
        this.plantes = plantes;
    }
    // Getter et Setter pour parcelles
    public List<Parcelle> getParcelles() {
        return parcelles;
    }
    public void setParcelles(List<Parcelle> parcelles) {
        this.parcelles = parcelles;
    }
    // Getter et Setter pour ressources
    public Ressources getRessources() {
        return ressources;
    }
    public void setRessources(Ressources ressources) {
        this.ressources = ressources;
    }
    // Ajouter un animal à la ferme
    public void ajouterAnimal(Animal animal) {
        animaux.add(animal);
        System.out.println("Animal ajouté: " + animal.getNom());
    }
    // Ajouter une plante à la ferme
    public void ajouterPlante(Plante plante) {
        plantes.add(plante);
        System.out.println("Plante ajoutée: " + plante.getNomPlante());
    }

    // Ajouter une parcelle à la ferme
    public void ajouterParcelle(Parcelle parcelle) {
        parcelles.add(parcelle);
        System.out.println("Parcelle ajoutée.");
    }

    // Gérer les ressources
    public void ajouterRessources(Ressources ressource) {
        this.ressources = ressource;
        System.out.println("Ressources ajoutées: Eau = " 
                         + ressource.getEau() 
                         + ", Engrais = " 
                         + ressource.getEngrais()
                        + ", Nourriture = "
                        + ressource.getNourriture());
    }

    // Afficher les informations sur la ferme
    public void afficherFerme() {
        System.out.println("----- Informations sur la ferme -----");
        System.out.println("Animaux: ");
        for (Animal animal : animaux) {
            animal.afficherDetails();
        }
        System.out.println("Plantes: ");
        for (Plante plante : plantes) {
            plante.afficherInfo();
        }
        System.out.println("Parcelles: ");
        for (Parcelle parcelle : parcelles) {
            System.out.println("Etat: " + parcelle.getEtat());
            if (parcelle.getPlante() != null) {
                parcelle.getPlante().afficherInfo();
            }
        }
        ressources.afficherEtat();
    }
    // Nourrir les animaux
    public void nourrirAnimaux() {
        for (Animal animal : animaux) {
            animal.manger();
        }
    }
    // Faire produire les animaux
    public void produireAnimaux() {
        for (Animal animal : animaux) {
            animal.produire();
        }
    }

    // Gérer l'arrosage et la nutrition des plantes
    public void entretenirPlantes() {
        for (Plante plante : plantes) {
            plante.pousser();
        }
    }

    // Consommer les ressources
    public void consommerRessources(int eau, int engrais, int nourritre) {
        for (Animal animal : animaux) {
            // Par exemple, chaque animal consomme de la nourriture
            ressources.consommerNourriture(nourritre); // Consommation fictive
        }

        for (Plante plante : plantes) {
            // Par exemple, chaque plante consomme de l'eau et des engrais
            ressources.consommerEau(eau); // Consommation fictive
            ressources.consommerEngrais(engrais); // Consommation fictive
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("----- Ferme -----\n");

        // Informations sur les animaux
        sb.append("Animaux: \n");
        for (Animal animal : animaux) {
            sb.append("  - ").append(animal.getNom()).append("\n");
        }

        // Informations sur les plantes
        sb.append("Plantes: \n");
        for (Plante plante : plantes) {
            sb.append("  - ").append(plante.getNomPlante()).append("\n");
        }

        // Informations sur les parcelles
        sb.append("Parcelles: \n");
        for (Parcelle parcelle : parcelles) {
            sb.append("  - Etat: ").append(parcelle.getEtat()).append("\n");
            if (parcelle.getPlante() != null) {
                sb.append("    Plante: ").append(parcelle.getPlante().getNomPlante()).append("\n");
            }
        }

        // Informations sur les ressources
        sb.append("Ressources: \n");
        sb.append("  - Eau: ").append(ressources.getEau()).append("\n");
        sb.append("  - Engrais: ").append(ressources.getEngrais()).append("\n");
        sb.append("  - Nourriture: ").append(ressources.getNourriture()).append("\n");

        return sb.toString();
    }
}
