public class Main3 {
    public static void main(String[] args) {
        Employee m1 = new Manager("Khanh", 3000, "DA");
        Employee m2 = new Manager("Yen", 3000, "IT");
        Employee m3 = new Manager("Huye", 3000, "HR");

        m1.displayInfo();
        m2.displayInfo();
        m3.displayInfo();
    }
}
