import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new OfficeEmployee("Nguyen Van A", 10_000_000));
        employees.add(new ProductionEmployee("Tran Thi B", 300, 20_000));
        employees.add(new ProductionEmployee("Le Van C", 150, 30_000));

        double totalSalary = 0;

        int pos = 1;
        for(Employee e : employees) {
            System.out.printf("%d. %s - Luong (%s):  %,.0f%n", pos++, e.getName(), e.getMajor(), e.calculateSalary());
            totalSalary += e.calculateSalary();
        }
        System.out.printf("Tong luong: %,.0f%n", totalSalary );
    }
}
