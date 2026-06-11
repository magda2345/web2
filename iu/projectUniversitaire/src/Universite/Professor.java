package Universite;

public class Professor {
    private String id;
    private String fullName;
    private String specialty;

    public Professor(String id, String fullName, String specialty) {
        this.id = id;
        this.fullName = fullName;
        this.specialty = specialty;
    }

    public String getFullName() { return fullName; }
    
    @Override
    public String toString() {
        return fullName + " [" + specialty + "]";
    }
}