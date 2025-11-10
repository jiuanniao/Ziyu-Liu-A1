import java.util.ArrayList;

/**
 * Main class containing the program entry point (main method), implementing the requirements for Part 3 and Part 5
 */
public class AssignmentOne {
    public static void main(String[] args) {
        // Part 3 – Using classes and objects
        System.out.println("===== Part 3: Create Healthcare Professional Objects & Print Details =====");
        // Create 3 General Practitioner objects
        GeneralPractitioner gp1 = new GeneralPractitioner(1001, "Zhang Jianguo", "General Clinic", 25);
        GeneralPractitioner gp2 = new GeneralPractitioner(1002, "Li Mei", "General Clinic", 20);
        GeneralPractitioner gp3 = new GeneralPractitioner(1003, "Wang Qiang", "General Clinic", 18);

        // Create 2 Pediatrician objects
        Pediatrician pedia1 = new Pediatrician(2001, "Chen Jing", "Pediatrics", "0-6 years old");
        Pediatrician pedia2 = new Pediatrician(2002, "Liu Fang", "Pediatrics", "7-12 years old");

        // Print details of all healthcare professionals
        gp1.printProfessionalDetails();
        System.out.println();
        gp2.printProfessionalDetails();
        System.out.println();
        gp3.printProfessionalDetails();
        System.out.println();
        pedia1.printProfessionalDetails();
        System.out.println();
        pedia2.printProfessionalDetails();

        System.out.println("------------------------------");

        // Part 5 – Collection of appointments
        System.out.println("\n===== Part 5: Appointment Collection Management =====");
        // Declare an ArrayList to store Appointment objects
        ArrayList<Appointment> appointmentList = new ArrayList<>();

        // Create 2 General Practitioner appointments
        createAppointment(appointmentList, "Zhao Xiaoming", "13800138001", "08:30", gp1);
        createAppointment(appointmentList, "Sun Xiaohong", "13900139001", "10:15", gp2);

        // Create 2 Pediatrician appointments
        createAppointment(appointmentList, "Li Xiaogang", "13700137001", "14:00", pedia1);
        createAppointment(appointmentList, "Zhou Xiaoli", "13600136001", "15:30", pedia2);

        // Print existing appointments
        System.out.println("\n----- Initial Appointment Records -----");
        printExistingAppointments(appointmentList);

        // Cancel an appointment (example: using Zhao Xiaoming's mobile number)
        System.out.println("\n----- Execute Appointment Cancellation -----");
        cancelBooking(appointmentList, "13800138001");

        // Print appointments again (verify cancellation result)
        System.out.println("\n----- Appointment Records After Cancellation -----");
        printExistingAppointments(appointmentList);

        System.out.println("------------------------------");
    }

    /**
     * Create an appointment and add it to the collection (supports polymorphism: accepts any HealthProfessional subclass object)
     * Validates the completeness of required information; appointment fails if incomplete
     */
    public static void createAppointment(ArrayList<Appointment> appointments, String patientName, String patientMobile, String timeSlot, HealthProfessional doctor) {
        // Validate required information (not null, not blank)
        if (patientName == null || patientName.trim().isEmpty() ||
            patientMobile == null || patientMobile.trim().isEmpty() ||
            timeSlot == null || timeSlot.trim().isEmpty() ||
            doctor == null) {
            System.out.println("Appointment failed: Required information is incomplete (name, mobile number, time slot, and doctor cannot be empty)!");
            return;
        }
        // Create appointment object and add to collection
        Appointment newAppointment = new Appointment(patientName, patientMobile, timeSlot, doctor);
        appointments.add(newAppointment);
        System.out.println("Appointment successful! Patient: " + patientName + " → Doctor: " + doctor.getName());
    }

    /**
     * Print all existing appointments; prompt if no appointments exist
     */
    public static void printExistingAppointments(ArrayList<Appointment> appointments) {
        if (appointments.isEmpty()) {
            System.out.println("There are currently no appointment records!");
            return;
        }
        System.out.println("Total " + appointments.size() + " appointment records:");
        for (int i = 0; i < appointments.size(); i++) {
            System.out.println("\n【Appointment " + (i + 1) + "】");
            appointments.get(i).printAppointmentDetails();
        }
    }

    /**
     * Cancel an appointment by patient's mobile number; prompt error if not found
     */
    public static void cancelBooking(ArrayList<Appointment> appointments, String patientMobile) {
        boolean isCancelled = false;
        // Traverse the collection to find the appointment matching the mobile number
        for (int i = 0; i < appointments.size(); i++) {
            Appointment appt = appointments.get(i);
            if (appt.getPatientMobile().equals(patientMobile)) {
                appointments.remove(i); // Remove the appointment
                isCancelled = true;
                break;
            }
        }
        if (isCancelled) {
            System.out.println("The appointment with mobile number " + patientMobile + " has been cancelled successfully!");
        } else {
            System.out.println("Cancellation failed: No appointment record found for mobile number " + patientMobile + "!");
        }
    }
}