package models.fichiers;

import java.io.*;

public class Fichier {
    private String cheminFichier;

    // Constructeur pour définir le chemin du fichier
    public Fichier(String cheminFichier) {
        this.cheminFichier = cheminFichier;
    }

    public String getCheminFichier() {
        return this.cheminFichier;
    }

    // Méthode pour écrire des données dans le fichier
    public void ecrire(String contenu) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(cheminFichier, true))) {
            writer.write(contenu);
            writer.newLine(); // Ajoute une nouvelle ligne
            System.out.println("Données écrites dans le fichier avec succès. Dans le chemin : " + this.getCheminFichier());
        } catch (IOException e) {
            System.out.println("Erreur lors de l'écriture dans le fichier.");
            e.printStackTrace();
        }
    }

    // Méthode pour lire les données du fichier
    public void lire() {
        try (BufferedReader reader = new BufferedReader(new FileReader(cheminFichier))) {
            String ligne;
            System.out.println("Contenu du fichier : ");
            while ((ligne = reader.readLine()) != null) {
                System.out.println(ligne);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Fichier non trouvé : " + cheminFichier);
        } catch (IOException e) {
            System.out.println("Erreur lors de la lecture du fichier.");
            e.printStackTrace();
        }
    }

    // Méthode pour effacer le contenu du fichier
    public void effacer() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(cheminFichier))) {
            // Écrire rien pour effacer le contenu
            System.out.println("Fichier effacé avec succès.");
        } catch (IOException e) {
            System.out.println("Erreur lors de l'effacement du fichier.");
            e.printStackTrace();
        }
    }
}
