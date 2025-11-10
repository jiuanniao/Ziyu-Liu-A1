/**
 * Subclass for General Practitioners, inherits from HealthProfessional, adding exclusive attributes and behaviors
 */
public class GeneralPractitioner extends HealthProfessional {
    // Exclusive instance variable: daily maximum consultations (differentiates general practitioners from other medical staff)
    private int dailyMaxConsultations;

    // Default constructor
    public GeneralPractitioner() {}

    // Constructor to initialize all instance variables (including parent class attributes)
    public GeneralPractitioner(int id, String name, String department, int dailyMaxConsultations) {
        super(id, name, department); // Call parent class constructor to initialize common attributes
        this.dailyMaxConsultations = dailyMaxConsultations;
    }

    // Print detailed information of the healthcare professional (including type, parent class attributes, and subclass-exclusive attributes)
    public void printProfessionalDetails() {
        System.out.println("=== Healthcare Professional Details ===");
        System.out.println("Type: General Practitioner");
        super.printDetails(); // Call parent class print method to reuse common attribute printing logic
        System.out.println("Daily Maximum Consultations: " + dailyMaxConsultations + " patients");
    }

    // Getter and Setter methods
    public int getDailyMaxConsultations() {
        return dailyMaxConsultations;
    }

    public void setDailyMaxConsultations(int dailyMaxConsultations) {
        this.dailyMaxConsultations = dailyMaxConsultations;
    }
}