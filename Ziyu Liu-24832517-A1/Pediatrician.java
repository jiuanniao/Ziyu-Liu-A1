/**
 * Subclass for Pediatricians, inherits from HealthProfessional, adding exclusive attributes and behaviors
 */
public class Pediatrician extends HealthProfessional {
    // Exclusive instance variable: specialized age range (differentiates pediatricians from general practitioners)
    private String specializedAgeRange;

    // Default constructor
    public Pediatrician() {}

    // Constructor to initialize all instance variables (including parent class attributes)
    public Pediatrician(int id, String name, String department, String specializedAgeRange) {
        super(id, name, department); // Call parent class constructor
        this.specializedAgeRange = specializedAgeRange;
    }

    // Print detailed information of the healthcare professional (including type, parent class attributes, and subclass-exclusive attributes)
    public void printProfessionalDetails() {
        System.out.println("=== Healthcare Professional Details ===");
        System.out.println("Type: Pediatrician");
        super.printDetails(); // Reuse parent class printing logic
        System.out.println("Specialized Age Range: " + specializedAgeRange);
    }

    // Getter and Setter methods
    public String getSpecializedAgeRange() {
        return specializedAgeRange;
    }

    public void setSpecializedAgeRange(String specializedAgeRange) {
        this.specializedAgeRange = specializedAgeRange;
    }
}