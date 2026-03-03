public class Student extends Person {
    String idStudent;
    double average;

    public Student(String name, int age, String idStudent, double average) {
        super(name, age);
        this.idStudent = idStudent;
        this.average = average;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("ID: " + idStudent);
        System.out.println("Average point: " + average);

    }
}
