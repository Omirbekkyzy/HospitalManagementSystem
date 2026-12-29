import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Doctors (both constructor types)
        Doctor d1 = new Doctor("Dr. Aisulu Kairat", 42, "Cardiology", 850000.0);
        Doctor d2 = new Doctor("Dr. Timur Nurpeisov", 37, "Neurology", 780000.0);
        Doctor d3 = new Doctor();
        d3.setName("Dr. Dana Serik");
        d3.setAge(34);
        d3.setSpecialization("Pediatrics");
        d3.setSalary(690000.0);

        Doctor[] doctors = {d1, d2, d3};

        // Patients (both constructor types)
        Patient p1 = new Patient("Alina Akhmetova", 28, "Arrhythmia", 5000.0);
        Patient p2 = new Patient("Dias Ospanov", 51, "Migraine", 2500.0);
        Patient p3 = new Patient();
        p3.setName("Madiyar Tolegen");
        p3.setAge(9);
        p3.setDiagnosis("Seasonal Flu");
        p3.addCharge(1500.0);

        Patient[] patients = {p1, p2, p3};

        // Common Person array demonstrating polymorphic displayInfo()
        Person[] people = {p1, p2, p3, d1, d2, d3};

        // Departments (aggregation)
        Department cardiologyDept = new Department("Cardiology & Neurology", new Doctor[]{d1, d2});
        Department pediatricsDept = new Department("Pediatrics", new Doctor[]{d3});
        Department[] departments = {cardiologyDept, pediatricsDept};

        // Appointments (association + composition)
        Appointment a1 = new Appointment(p1, d1, "2026-12-31", "10:00", "Room 204");
        Appointment a2 = new Appointment(p2, d2, "2026-12-31", "11:30", "Room 305");
        Appointment a3 = new Appointment(p3, d3, "2027-01-02", "09:15", "Room 108");
        Appointment[] appointments = {a1, a2, a3};

        System.out.println("=== Polymorphic displayInfo() Demo ===");
        for (Person person : people) {
            person.displayInfo();
        }

        // Demonstrate live specialization update reflected in Appointment
        System.out.println("\n=== Specialization Update Reflection Demo ===");
        System.out.println("Before update:");
        a1.displayAppointment();
        d1.setSpecialization("Interventional Cardiology");
        System.out.println("After updating d1 specialization:");
        a1.displayAppointment();

        // Console Menu
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a menu number.");
                scanner.nextLine();
                continue;
            }
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> displayPatients(patients);
                case 2 -> displayDoctors(doctors);
                case 3 -> displayDepartments(departments);
                case 4 -> displayAppointments(appointments);
                case 5 -> findPersonById(people, scanner);
                case 6 -> handleCharge(patients, scanner);
                case 7 -> handlePayment(patients, scanner);
                case 8 -> handleSpecializationUpdate(doctors, scanner);
                case 0 -> {
                    System.out.println("Exiting Hospital Management System.");
                    running = false;
                }
                default -> System.out.println("Unknown option. Please try again.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- Hospital Management Menu ---");
        System.out.println("1 - Display all patients");
        System.out.println("2 - Display all doctors");
        System.out.println("3 - Display departments and their doctors");
        System.out.println("4 - Display appointments and their details");
        System.out.println("5 - Find a person by ID");
        System.out.println("6 - Add a patient charge");
        System.out.println("7 - Pay a patient bill");
        System.out.println("8 - Update a doctor's specialization");
        System.out.println("0 - Exit");
        System.out.print("Choice: ");
    }

    private static void displayPatients(Patient[] patients) {
        for (Patient p : patients) {
            p.displayInfo();
        }
    }

    private static void displayDoctors(Doctor[] doctors) {
        for (Doctor d : doctors) {
            d.displayInfo();
        }
    }

    private static void displayDepartments(Department[] departments) {
        for (Department dept : departments) {
            dept.displayDepartmentInfo();
        }
    }

    private static void displayAppointments(Appointment[] appointments) {
        for (Appointment app : appointments) {
            app.displayAppointment();
        }
    }

    private static Person findPerson(Person[] people, int id) {
        for (Person p : people) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private static void findPersonById(Person[] people, Scanner scanner) {
        int id = readInt(scanner, "Enter person ID: ");
        if (id == Integer.MIN_VALUE) return;
        Person found = findPerson(people, id);
        if (found == null) {
            System.out.println("No person found with ID " + id);
        } else {
            found.displayInfo();
        }
    }

    private static void handleCharge(Patient[] patients, Scanner scanner) {
        int id = readInt(scanner, "Enter patient ID: ");
        if (id == Integer.MIN_VALUE) return;
        Patient patient = findPatient(patients, id);
        if (patient == null) {
            System.out.println("Patient not found with ID " + id);
            return;
        }
        double amount = readDouble(scanner, "Enter charge amount: ");
        if (Double.isNaN(amount)) return;

        if (patient.addCharge(amount)) {
            System.out.println("Charge added. New balance: " + patient.getOutstandingBalance());
        } else {
            System.out.println("Charge rejected. Balance remains: " + patient.getOutstandingBalance());
        }
    }

    private static void handlePayment(Patient[] patients, Scanner scanner) {
        int id = readInt(scanner, "Enter patient ID: ");
        if (id == Integer.MIN_VALUE) return;
        Patient patient = findPatient(patients, id);
        if (patient == null) {
            System.out.println("Patient not found with ID " + id);
            return;
        }
        double amount = readDouble(scanner, "Enter payment amount: ");
        if (Double.isNaN(amount)) return;

        if (patient.payBill(amount)) {
            System.out.println("Payment accepted. New balance: " + patient.getOutstandingBalance());
        } else {
            System.out.println("Payment rejected. Balance remains: " + patient.getOutstandingBalance());
        }
    }

    private static void handleSpecializationUpdate(Doctor[] doctors, Scanner scanner) {
        int id = readInt(scanner, "Enter doctor ID: ");
        if (id == Integer.MIN_VALUE) return;
        Doctor doctor = findDoctor(doctors, id);
        if (doctor == null) {
            System.out.println("Doctor not found with ID " + id);
            return;
        }
        System.out.print("Enter new specialization: ");
        String spec = scanner.nextLine();
        String before = doctor.getSpecialization();
        doctor.setSpecialization(spec);
        if (!before.equals(doctor.getSpecialization())) {
            System.out.println("Updated specialization to: " + doctor.getSpecialization());
        } else {
            System.out.println("Specialization unchanged (invalid input).");
        }
    }

    private static Patient findPatient(Patient[] patients, int id) {
        for (Patient p : patients) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    private static Doctor findDoctor(Doctor[] doctors, int id) {
        for (Doctor d : doctors) {
            if (d.getId() == id) return d;
        }
        return null;
    }

    private static int readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid integer input.");
            scanner.nextLine();
            return Integer.MIN_VALUE;
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private static double readDouble(Scanner scanner, String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid numeric input.");
            scanner.nextLine();
            return Double.NaN;
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }
}