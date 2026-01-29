// ShapeTest.java
public class ShapeTest {

    public static void main(String[] args) {

        // Polymorphism: Shape reference holding child objects
        Shape s1 = new Circle(5, "Red", true);
        Shape s2 = new Rectangle(4, 6, "Blue", false);
        Shape s3 = new Triangle(3, 4, "Green", true);

        // Store shapes in an array
        Shape[] shapes = {s1, s2, s3};

        // Loop through shapes
        for (Shape shape : shapes) {
            System.out.println(shape);
            System.out.println("----------------------");
        }
    }
}


