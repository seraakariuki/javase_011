// Triangle.java
public class Triangle extends Shape {

    private double base;
    private double height;

    public Triangle(double base, double height, String color, boolean filled) {
        super(color, filled);
        this.base = base;
        this.height = height;
    }

    @Override
    public double getArea() {
        return 0.5 * base * height;
    }

    // Simple perimeter assumption (equilateral)
    @Override
    public double getPerimeter() {
        return 3 * base;
    }

    @Override
    public String toString() {
        return "Triangle -> " + super.toString() +
                ", Base: " + base +
                ", Height: " + height +
                ", Area: " + getArea() +
                ", Perimeter: " + getPerimeter();
    }
}


