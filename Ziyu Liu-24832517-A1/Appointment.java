/**
 * Appointment class, encapsulates patient information, appointment time slot, and attending doctor (supports polymorphism)
 */
public class Appointment {
    // Patient information: name, mobile number (the assignment allows these as direct instance variables; no separate Patient class needed)
    private String patientName;
    private String patientMobile;
    // Appointment time slot (e.g., "08:00", "14:30")
    private String timeSlot;
    // Attending doctor (parent class reference, supports polymorphism: can accept subclass objects like GeneralPractitioner/Pediatrician)
    private HealthProfessional attendingDoctor;

    // Default constructor
    public Appointment() {}

    // Constructor to initialize all instance variables
    public Appointment(String patientName, String patientMobile, String timeSlot, HealthProfessional attendingDoctor) {
        this.patientName = patientName;
        this.patientMobile = patientMobile;
        this.timeSlot = timeSlot;
        this.attendingDoctor = attendingDoctor;
    }

    // Method to print all instance variables
    public void printAppointmentDetails() {
        System.out.println("Patient Name: " + patientName);
        System.out.println("Patient Mobile: " + patientMobile);
        System.out.println("Appointment Time Slot: " + timeSlot);
        System.out.println("Attending Doctor: " + attendingDoctor.getName() + " (ID: " + attendingDoctor.getId() + ")");
        System.out.println("Doctor's Department: " + attendingDoctor.getDepartment());
    }

    // Getter method (required for finding appointments by mobile number when canceling bookings)
    public String getPatientMobile() {
        return patientMobile;
    }

    // Other Getter/Setter methods (optional, for future extensions)
    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public void setPatientMobile(String patientMobile) {
        this.patientMobile = patientMobile;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }

    public HealthProfessional getAttendingDoctor() {
        return attendingDoctor;
    }

    public void setAttendingDoctor(HealthProfessional attendingDoctor) {
        this.attendingDoctor = attendingDoctor;
    }
}