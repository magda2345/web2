package Universite;
public class Course {
    private String code;
    private String title;
    private int credits;
    private Department department;
    private Professor professor;

    public Course(String code, String title, int credits, Department department, Professor professor) {
        this.code = code;
        this.title = title;
        this.credits = credits;
        this.department = department;
        this.professor = professor;
    }

    // Getters pour l'affichage tableau
    public Object[] toRow() {
        return new Object[]{
            code, 
            title, 
            department.getFacultyName(), 
            department.getName(), 
            (professor != null ? professor.getFullName() : "Non assigné"),
            credits
        };
    }
}
