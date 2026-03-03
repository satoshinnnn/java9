abstract class Employee {

    String name;

    public Employee(String name) {
        this.name = name;
    }

    public abstract double  calculateSalary();

    public abstract String getMajor();

    public String getName() {
        return name;
    }
}
