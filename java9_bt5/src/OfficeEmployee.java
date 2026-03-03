public class OfficeEmployee extends Employee{

    double baseSalary;

    public OfficeEmployee(String name, double baseSalary) {
        super(name);
        this.baseSalary = baseSalary;
    }

    public String getMajor() {
        return "Office";
    }

    @Override
    public double calculateSalary() {
        return baseSalary;
    }
}
