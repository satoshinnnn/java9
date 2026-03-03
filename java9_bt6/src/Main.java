import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<Shape> shapes = new ArrayList<>();

        shapes.add(new Circle(5));
        shapes.add(new Rectangle(3, 4));
        shapes.add(new Rectangle(6)); // Hình vuông (Overloading constructor)

        double totalArea = 0;

        int pos = 1;
        for (Shape shape : shapes) {
            if(shape instanceof Circle) {
                Circle circle = (Circle) shape;
                System.out.printf("%d. Hình tròn (r=%.1f) - Diện tích: %.2f\n",
                        pos++, circle.getRadius(), circle.calculateArea());
            } else if (shape instanceof Rectangle) {
                Rectangle rectangle = (Rectangle) shape;
                if (rectangle.getWidth()==rectangle.getHeight()) {
                    System.out.printf("%d. Hình vuong (d=%.1f) - Diện tích: %.2f\n",
                            pos++, rectangle.getWidth(), rectangle.calculateArea());
                } else {
                    System.out.printf("%d. Hình chu nhat (%.1f x %.1f) - Diện tích: %.2f\n",
                            pos++, rectangle.getWidth(), rectangle.getHeight(), rectangle.calculateArea());
                }
            }
            totalArea += shape.calculateArea();
        }

        System.out.printf("Tong dien tich: %.1f" , totalArea);
    }

}
