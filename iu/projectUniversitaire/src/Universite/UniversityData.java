package Universite;

import java.util.ArrayList;
import java.util.List;

public class UniversityData {
    // Pattern Singleton pour accès global
    private static UniversityData instance;
    
    private List<Department> departments;
    private List<Professor> professors;
    private List<Course> courses;

    private UniversityData() {
        departments = new ArrayList<>();
        professors = new ArrayList<>();
        courses = new ArrayList<>();
        initData();
    }

    public static UniversityData getInstance() {
        if (instance == null) instance = new UniversityData();
        return instance;
    }

    private void initData() {
        // 1. Faculté des Sciences (FS)
        departments.add(new Department("Informatique", "Faculté des Sciences"));
        departments.add(new Department("Mathématiques", "Faculté des Sciences"));
        departments.add(new Department("Physique", "Faculté des Sciences"));

        // 2. Faculté de Droit et Gestion (FDG)
        departments.add(new Department("Droit Civil", "Droit et Gestion"));
        departments.add(new Department("Gestion des Entreprises", "Droit et Gestion"));
        departments.add(new Department("Économie", "Droit et Gestion"));

        // 3. Faculté des Lettres (FSL)
        departments.add(new Department("Sociologie", "Sciences Humaines"));
        departments.add(new Department("Psychologie", "Sciences Humaines"));
        departments.add(new Department("Philosophie", "Sciences Humaines"));

        // 4. Faculté de Génie (FGI)
        departments.add(new Department("Génie Civil", "Génie Industriel"));
        departments.add(new Department("Électromécanique", "Génie Industriel"));
        departments.add(new Department("Architecture", "Génie Industriel"));

        // Professeurs par défaut
        professors.add(new Professor("P01", "Dr. Jean Pierre", "Informatique"));
        professors.add(new Professor("P02", "Me. Marie Curie", "Physique"));
        professors.add(new Professor("P03", "Prof. Alan Turing", "Mathématiques"));
    }

    public List<Department> getDepartments() { return departments; }
    public List<Professor> getProfessors() { return professors; }
    public List<Course> getCourses() { return courses; }
    
    public void addCourse(Course c) { courses.add(c); }
    public void addProfessor(Professor p) { professors.add(p); }
}
