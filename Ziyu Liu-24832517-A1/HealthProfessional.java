
public class HealthProfessional {
    // Required instance variables: ID (numbers only), name, and the added common attribute "department"
    private int id;
    private String name;
    private String department; // Common attribute: e.g., "General Clinic", "Cardiology", "Pediatrics"

    // Default constructor
    public HealthProfessional() {}

    // Constructor to initialize all instance variables
    public HealthProfessional(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    // Method to print all instance variables (base printing function of the parent class)
    public void printDetails() {
        System.out.println("Health Professional ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }

    // Getter methods (subclasses and the Appointment class need to access parent class attributes)
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    // Setter methods (optional, for possible attribute modifications later)
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
