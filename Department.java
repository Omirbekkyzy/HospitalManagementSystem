public class Department {
    private String name;
    private Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        this.name = Person.isNonBlank(name) ? name.trim() : "General";
        if (doctors == null) {
            this.doctors = new Doctor[0];
        } else {
            this.doctors = doctors.clone();
        }
    }

    public String getName() {
        return name;
    }

    public Doctor[] getDoctors() {
        return doctors.clone();
    }

    public void displayDepartmentInfo() {
        System.out.println("Department: " + name);
        if (doctors.length == 0) {
            System.out.println("  No doctors assigned.");
            return;
        }
        for (Doctor doctor : doctors) {
            if (doctor != null) {
                System.out.println("  - " + doctor);
            }
        }
    }
}