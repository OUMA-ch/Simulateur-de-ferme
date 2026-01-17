import java.util.Scanner;
import models.animaux.Mouton;
import models.animaux.Poule;
import models.animaux.Vache;
import models.ferme.Ferme;
import models.fichiers.Fichier;
import models.parcelle.Parcelle;
import models.plantes.Ble;
import models.plantes.EtatPlante;
import models.plantes.Mais;
import models.ressources.Ressources;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Ferme ferme = new Ferme();
 
        // Ajouter des ressources à la ferme
        System.out.println("Entrez les quantités de ressources:");
        System.out.print("Eau: ");
        int eau = scanner.nextInt();
        System.out.print("Engrais: ");
        int engrais = scanner.nextInt();
        System.out.print("Nourriture: ");
        int nourriture = scanner.nextInt();

        Ressources ressources = new Ressources(eau, engrais, nourriture);
        ferme.ajouterRessources(ressources);

        boolean continuer = true;

        while (continuer) {
            System.out.println("\nMenu:");
            System.out.println("1. Ajouter un animal");
            System.out.println("2. Ajouter une plante");
            System.out.println("3. Ajouter une parcelle");
            System.out.println("4. Afficher l'état de la ferme");
            System.out.println("5. Consommer les ressources");
            System.out.println("6. Nourrir les animaux");
            System.out.println("7. Faire produire les animaux");
            System.out.println("8. Entretenir les plantes");
            System.out.println("9. Quitter");
            System.out.print("Choix: ");
            int choix = scanner.nextInt();
            scanner.nextLine(); // Consommer la nouvelle ligne après le choix

            switch (choix) {
                case 1:
                    // Ajouter un animal
                    System.out.println("Entrez le type d'animal à ajouter (1: Mouton, 2: Poule, 3: Vache): ");
                    int typeAnimal = scanner.nextInt();
                    scanner.nextLine(); // Consommer la nouvelle ligne

                    System.out.print("Nom de l'animal: ");
                    String nomAnimal = scanner.nextLine();

                    System.out.print("Âge de l'animal: ");
                    int ageAnimal = scanner.nextInt();
                    scanner.nextLine(); // Consommer la nouvelle ligne

                    if (typeAnimal == 1) {
                        System.out.print("Type de laine: ");
                        String laine = scanner.nextLine();
                        System.out.print("Poids (kg): ");
                        int poids = scanner.nextInt();
                        Mouton mouton = new Mouton(nomAnimal, ageAnimal, laine, poids);
                        ferme.ajouterAnimal(mouton);
                        mouton.afficherDetails();

                        // ajouter au fichiers Animaux
                        Fichier fichier = new Fichier("fichiers/animaux/animaux.txt");
                        fichier.ecrire(mouton.toString());
                    } else if (typeAnimal == 2) {
                        System.out.print("Nombre d'œufs par semaine: ");
                        int oeufs = scanner.nextInt();
                        System.out.print("Race: ");
                        scanner.nextLine(); // Consommer la nouvelle ligne
                        String race = scanner.nextLine();
                        Poule poule = new Poule(nomAnimal, ageAnimal, oeufs, race);
                        ferme.ajouterAnimal(poule);
                        poule.afficherDetails();

                        // ajouter au fichiers Animaux
                        Fichier fichier = new Fichier("fichiers/animaux/animaux.txt");
                        fichier.ecrire(poule.toString());
                    } else if (typeAnimal == 3) {
                        System.out.print("Couleur: ");
                        String couleur = scanner.nextLine();
                        System.out.print("Production de lait (litres/jour): ");
                        int lait = scanner.nextInt();
                        Vache vache = new Vache(nomAnimal, ageAnimal, couleur, lait);
                        ferme.ajouterAnimal(vache);
                        vache.afficherDetails();

                        // ajouter au fichiers Animaux
                        Fichier fichier = new Fichier("fichiers/animaux/animaux.txt");
                        fichier.ecrire(vache.toString());
                    }
                    break;

                case 2:
                    // Ajouter une plante
                    int typePlante = 1;
                    do {
                        System.out.println("Entrez le type de plante à ajouter (1: Mais, 2: Blé): ");
                        typePlante = scanner.nextInt();
                        scanner.nextLine(); // Consommer la nouvelle ligne
                    } while (typePlante != 1 && typePlante != 2);

                    System.out.print("Nom de la plante: ");
                    String nomPlante = scanner.nextLine();

                    System.out.print("Couleur de la plante: ");
                    String couleurPlante = scanner.nextLine();

                    System.out.print("Age de la plante: ");
                    int agePlante = scanner.nextInt();
                    scanner.nextLine(); // Consommer la nouvelle ligne

                    System.out.print("Description de l'état de la plante: ");
                    String descriptionEtat = scanner.nextLine();

                    System.out.print("Niveau d'hydratation (0-100): ");
                    int hydratation = scanner.nextInt();

                    System.out.print("Niveau de nutrition (0-100): ");
                    int nutrition = scanner.nextInt();

                    System.out.print("Niveau de santé (0-100): ");
                    int sante = scanner.nextInt();
                    scanner.nextLine(); // Consommer la nouvelle ligne

                    EtatPlante etatPlante = new EtatPlante(descriptionEtat, hydratation, nutrition, sante);

                    if (typePlante == 1) {
                        System.out.print("Nombre d'épis: ");
                        int nombreEpis = scanner.nextInt();
                        Mais mais = new Mais(nomPlante, couleurPlante, etatPlante, agePlante, nombreEpis);
                        ferme.ajouterPlante(mais);

                        // ajouter au fichiers Plantes
                        Fichier fichier = new Fichier("fichiers/plantes/plantes.txt");
                        fichier.ecrire(mais.toString());
                    } else if (typePlante == 2) {
                        System.out.print("Nombre de feuilles: ");
                        int nombreFeuilles = scanner.nextInt();
                        System.out.print("Hauteur maximale (cm): ");
                        double hauteurMaximale = scanner.nextDouble();
                        Ble ble = new Ble(nomPlante, couleurPlante, etatPlante, agePlante, nombreFeuilles,
                                hauteurMaximale);
                        ferme.ajouterPlante(ble);

                        // ajouter au fichiers Plantes
                        Fichier fichier = new Fichier("fichiers/plantes/plantes.txt");
                        fichier.ecrire(ble.toString());
                    }
                    break;

                case 3:
                    // Ajouter une parcelle
                    Parcelle parcelle = new Parcelle();
                    ferme.ajouterParcelle(parcelle);

                    // ajouter au fichiers Plantes
                    Fichier fichier = new Fichier("fichiers/parcelles/parcelles.txt");
                    fichier.ecrire(parcelle.toString());
                    break;

                case 4:
                    // Afficher l'état de la ferme
                    ferme.afficherFerme();

                    System.out.println("----------------------- Plante");
                    // lire les donnees de fichier plantes
                    Fichier fichierPlantes = new Fichier("fichiers/plantes/plantes.txt");
                    fichierPlantes.lire();
                    System.out.println("----------------------- Animaux");
                    // lire les donnees de fichier animaux
                    Fichier fichierAnimaux = new Fichier("fichiers/animaux/animaux.txt");
                    fichierAnimaux.lire();
                    System.out.println("----------------------- Parcelles");
                    // lire les donnees de fichier parcelles
                    Fichier fichierParcelles = new Fichier("fichiers/parcelles/parcelles.txt");
                    fichierParcelles.lire();
                    break;

                case 5:
                    // Consommer les ressources
                    System.out.print("Entrez la quantité d'eau à consommer (en litres) : ");
                    int eau1 = scanner.nextInt();

                    System.out.print("Entrez la quantité d'engrais à consommer (en kg) : ");
                    int engrais1 = scanner.nextInt();

                    System.out.print("Entrez la quantité de nourriture à consommer (en kg) : ");
                    int nourritre1 = scanner.nextInt();

                    // Appel à la méthode consommerRessources avec les valeurs entrées
                    ferme.consommerRessources(eau1, engrais1, nourritre1);

                    // Affichage de l'état des ressources après consommation
                    System.out.println("Ressources après consommation :");
                    System.out.println("Eau restante: " + ferme.getRessources().getEau() + " litres");
                    System.out.println("Engrais restant: " + ferme.getRessources().getEngrais() + " kg");
                    System.out.println("Nourriture restante: " + ferme.getRessources().getNourriture() + " kg");

                    break;

                case 6:
                    // Nourrir les animaux
                    ferme.nourrirAnimaux();
                    break;

                case 7:
                    // Faire produire les animaux
                    ferme.produireAnimaux();
                    break;

                case 8:
                    // Entretenir les plantes
                    ferme.entretenirPlantes();
                    break;

                case 9:
                    // Quitter le programme
                    continuer = false;
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide. Veuillez réessayer.");
                    break;
            }
        }

        scanner.close();
    }
}
