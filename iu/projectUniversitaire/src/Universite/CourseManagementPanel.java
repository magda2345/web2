package Universite;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CourseManagementPanel extends JPanel {
    private JTextField txtCode, txtTitle, txtCredits;
    private JComboBox<Department> comboDept;
    private JComboBox<Professor> comboProf;
    private JTable table;
    private DefaultTableModel tableModel;

    public CourseManagementPanel() {
        setLayout(new BorderLayout(10, 10));

        // --- Formulaire (Ouest) ---
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Nouveau Cours"));
        
        txtCode = new JTextField();
        txtTitle = new JTextField();
        txtCredits = new JTextField();
        
        // Remplir les combobox avec les données
        comboDept = new JComboBox<>(UniversityData.getInstance().getDepartments().toArray(new Department[0]));
        comboProf = new JComboBox<>(UniversityData.getInstance().getProfessors().toArray(new Professor[0]));

        formPanel.add(new JLabel("Code Cours:")); formPanel.add(txtCode);
        formPanel.add(new JLabel("Titre:")); formPanel.add(txtTitle);
        formPanel.add(new JLabel("Crédits:")); formPanel.add(txtCredits);
        formPanel.add(new JLabel("Département:")); formPanel.add(comboDept);
        formPanel.add(new JLabel("Professeur:")); formPanel.add(comboProf);

        JButton btnAdd = new JButton("Enregistrer le Cours");
        btnAdd.setBackground(new Color(70, 130, 180));
        btnAdd.setForeground(Color.WHITE);
        
        JButton btnClear = new JButton("Effacer");
        
        formPanel.add(btnClear);
        formPanel.add(btnAdd);
        
        JPanel westContainer = new JPanel(new BorderLayout());
        westContainer.add(formPanel, BorderLayout.NORTH);
        westContainer.setPreferredSize(new Dimension(300, 0));
        add(westContainer, BorderLayout.WEST);

        // --- Tableau (Centre) ---
        String[] cols = {"Code", "Titre", "Faculté", "Dépt", "Professeur", "Crédits"};
        tableModel = new DefaultTableModel(cols, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // --- Actions ---
        btnAdd.addActionListener(e -> addCourse());
        btnClear.addActionListener(e -> clearFields());
    }

    private void addCourse() {
        try {
            String code = txtCode.getText();
            String title = txtTitle.getText();
            int credits = Integer.parseInt(txtCredits.getText());
            Department dept = (Department) comboDept.getSelectedItem();
            Professor prof = (Professor) comboProf.getSelectedItem();

            if(code.isEmpty() || title.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs.");
                return;
            }

            Course c = new Course(code, title, credits, dept, prof);
            UniversityData.getInstance().addCourse(c);
            
            // Mise à jour du tableau
            tableModel.addRow(c.toRow());
            clearFields();
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Le crédit doit être un nombre entier.");
        }
    }

    private void clearFields() {
        txtCode.setText("");
        txtTitle.setText("");
        txtCredits.setText("");
    }
}
