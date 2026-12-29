public class Person {
    protected int id;
    private String name;
    private int age;
    private static int idGenerator = 1;

    public Person() {
        this.id = idGenerator++;
        this.name = "Unknown";
        this.age = 0;
    }

    public Person(String name, int age) {
        this.id = idGenerator++;
        this.name = isValidName(name) ? name.trim() : "Unknown";
        this.age = isValidAge(age) ? age : 0;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        if (isValidName(name)) {
            this.name = name.trim();
        }
    }

    public void setAge(int age) {
        if (isValidAge(age)) {
            this.age = age;
        }
    }

    // Package-private helpers used by subclasses and same-package classes
    static boolean isNonBlank(String value) {
        return value != null && !value.trim().isEmpty();
    }

    static boolean isFiniteNonNegative(double value) {
        return Double.isFinite(value) && value >= 0.0;
    }

    private boolean isValidName(String value) {
        return isNonBlank(value);
    }

    private boolean isValidAge(int value) {
        return value >= 0 && value <= 120;
    }

    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Person{id=" + id + ", name='" + name + "', age=" + age + "}";
    }
}