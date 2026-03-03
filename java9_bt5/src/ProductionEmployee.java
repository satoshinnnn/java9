public class ProductionEmployee extends Employee{

    int numOfProducts;
    double price;

    public ProductionEmployee(String name, int numOfProducts, double price) {
        super(name);
        this.numOfProducts = numOfProducts;
        this.price = price;
    }

    public String getMajor() {
        return "Production";
    }

    @Override
    public double calculateSalary() {
        return numOfProducts*price;
    }
}
