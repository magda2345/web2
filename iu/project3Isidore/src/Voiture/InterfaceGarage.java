package gestionvoitures;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

// Classe Voiture
public class Voiture {
    private String marque;
    private String modele;
    private String immatriculation;
    private int annee;
    private boolean disponible;

    public Voiture(String marque, String modele, String immatriculation, int annee) {
        this.marque = marque;
        this.modele = modele;
        this.immatriculation = immatriculation;
        this.annee = annee;
        this.disponible = true;
    }

    public String getMarque() { return marque; }
    public String getModele() { return modele; }
    public String getImmatriculation() { return immatriculation; }
    public int getAnnee() { return annee; }
    public boolean estDisponible() { return disponible; }

    public void louer() { disponible = false; }
    public void retourner() { disponible = true; }
}

// Classe Garage
class Garage {
    private ArrayList<Voiture> voitures = new ArrayList<>();

    public void ajouterVoiture(Voiture voiture) {
        voitures.add(voiture);
    }

    public void supprimerVoiture(String immatriculation) {
        voitures.removeIf(v -> v.getImmatriculation().equalsIgnoreCase(immatriculation));
    }

    public Voiture rechercherVoiture(String modele) {
        for (Voiture v : voitures) {
            if (v.getModele().equalsIgnoreCase(modele)) {
                return v;
            }
        }
        return null;
    }

    public ArrayList<Voiture> getVoitures() {
        return voitures;
    }
}

// Interface graphique
public class InterfaceGarage extends JFrame {
    private Garage garage = new Garage();

    public InterfaceGarage() {
        setTitle("Gestion de Voitures");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JButton ajouterBtn = new JButton("Ajouter une voiture");
        JButton afficherBtn = new JButton("Afficher les voitures");
        JButton supprimerBtn = new JButton("Supprimer une voiture");

        ajouterBtn.addActionListener(e -> {
            String marque = JOptionPane.showInputDialog("Marque:");
            String modele = JOptionPane.showInputDialog("Modèle:");
            String immatriculation = JOptionPane.showInputDialog("Immatriculation:");
            int annee = Integer.parseInt(JOptionPane.showInputDialog("Année:"));

            Voiture voiture = new Voiture(marque, modele, immatriculation, annee);
            garage.ajouterVoiture(voiture);
            JOptionPane.showMessageDialog(null, "Voiture ajoutée !");
        });

        afficherBtn.addActionListener(e -> {
            StringBuilder sb = new StringBuilder("Voitures:\n");
            for (Voiture v : garage.getVoitures()) {
                sb.append(v.getMarque()).append(" ").append(v.getModele())
                  .append(" - ").append(v.getImmatriculation())
                  .append(" (").append(v.estDisponible() ? "Disponible" : "Louée").append(")\n");
            }
            JOptionPane.showMessageDialog(null, sb.toString());
        });

        supprimerBtn.addActionListener(e -> {
            String immatriculation = JOptionPane.showInputDialog("Immatriculation à supprimer:");
            garage.supprimerVoiture(immatriculation);
            JOptionPane.showMessageDialog(null, "Voiture supprimée (si elle existait).");
        });

        add(ajouterBtn);
        add(afficherBtn);
        add(supprimerBtn);
        setVisible(true);
    }

    public static void main(String[] args) {
        new InterfaceGarage();
    }
}