package Universite;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import java.awt.*;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FacultyPanel extends JPanel {

    public FacultyPanel() {
        setLayout(new BorderLayout());
        
        // Création de la racine
        DefaultMutableTreeNode root = new DefaultMutableTreeNode("OmniCampus Université");
        
        List<Department> depts = UniversityData.getInstance().getDepartments();
        
        // Regrouper les départements par Faculté (Magie des Streams Java 8)
        Map<String, List<Department>> departmentsByFaculty = depts.stream()
                .collect(Collectors.groupingBy(Department::getFacultyName));

        // Construire l'arbre
        for (String facultyName : departmentsByFaculty.keySet()) {
            DefaultMutableTreeNode facultyNode = new DefaultMutableTreeNode(facultyName);
            for (Department d : departmentsByFaculty.get(facultyName)) {
                facultyNode.add(new DefaultMutableTreeNode(d.getName()));
            }
            root.add(facultyNode);
        }

        JTree tree = new JTree(root);
        add(new JScrollPane(tree), BorderLayout.CENTER);
        
        JLabel title = new JLabel("Structure Académique", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        add(title, BorderLayout.NORTH);
    }
}
