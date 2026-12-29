public class Appointment {
    private final Patient patient;
    private final Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room);
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public AppointmentDetails getDetails() {
        return details;
    }

    public void displayAppointment() {
        System.out.println("Appointment:");
        System.out.println("  Details: " + details);
        System.out.println("  Patient: " + (patient != null ? patient : "None"));
        System.out.println("  Doctor : " + (doctor != null ? doctor : "None"));
    }
}