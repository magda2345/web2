package Universite;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("OmniCampus Manager - Système de Gestion Universitaire");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Barre de Menu
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("Fichier");
        JMenuItem exitItem = new JMenuItem("Quitter");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);

        // Onglets
        JTabbedPane tabbedPane = new JTabbedPane();
        
        // Onglet 1: Gestion des cours (Icônes simulées par texte ici)
        tabbedPane.addTab("Gestion des Cours", new CourseManagementPanel());
        
        // Onglet 2: Vue Structurelle
        tabbedPane.addTab("Facultés & Départements", new FacultyPanel());
        
        // Onglet 3: Espace Professeur (Placeholder pour montrer l'extensibilité)
        JPanel profPanel = new JPanel();
        profPanel.add(new JLabel("Module de gestion détaillée des professeurs (À venir)"));
        tabbedPane.addTab("Professeurs", profPanel);

        add(tabbedPane, BorderLayout.CENTER);
        
        // Pied de page
        JLabel footer = new JLabel("© 2023 OmniCampus - Version 1.0 Beta", SwingConstants.CENTER);
        footer.setBorder(BorderFactory.createEmptyBorder(5,0,5,0));
        add(footer, BorderLayout.SOUTH);
    }
}
