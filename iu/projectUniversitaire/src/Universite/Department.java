package Universite;
import java.util.ArrayList;
import java.util.List;

public class Department {
    private String name;
    private String facultyName;

    public Department(String name, String facultyName) {
        this.name = name;
        this.facultyName = facultyName;
    }

    public String getName() { return name; }
    public String getFacultyName() { return facultyName; }
    
    @Override
    public String toString() {
        return name + " (" + facultyName + ")";
    }
}