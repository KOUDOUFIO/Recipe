package main;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestionEtudiants {
    private List<Etudiant> listeEtudiants = new ArrayList<>();
    private final String fichier = "etudiants.txt";

    public void ajouterEtudiant(Etudiant e) {
        listeEtudiants.add(e);
    }

    public List<Etudiant> getListeEtudiants() {
        return listeEtudiants;
    }

    public void sauvegarderDansFichier() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fichier))) {
            for (Etudiant e : listeEtudiants) {
                bw.write(e.getNom() + ";" + e.getNote());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erreur sauvegarde : " + e.getMessage());
        }
    }

    public void chargerDepuisFichier() {
        listeEtudiants.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(fichier))) {
            String ligne;
            while ((ligne = br.readLine()) != null) {
                String[] parts = ligne.split(";");
                if (parts.length == 2) {
                    String nom = parts[0];
                    double note = Double.parseDouble(parts[1]);
                    listeEtudiants.add(new Etudiant(nom, note));
                }
            }
        } catch (IOException e) {
            System.out.println("Erreur lecture fichier : " + e.getMessage());
        }
    }
}
