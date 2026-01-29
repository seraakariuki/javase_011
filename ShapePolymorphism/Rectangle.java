// Rectangle.java
public class Rectangle extends Shape {

    private double width;
    private double height;

    public Rectangle(double width, double height, String color, boolean filled) {
        super(color, filled);
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public String toString() {
        return "Rectangle -> " + super.toString() +
                ", Width: " + width +
                ", Height: " + height +
                ", Area: " + getArea() +
                ", Perimeter: " + getPerimeter();
    }
}
