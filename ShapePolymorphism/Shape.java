// Shape.java
public abstract class Shape {

    protected String color;
    protected boolean filled;

    // Constructor
    public Shape(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    // Abstract methods
    public abstract double getArea();
    public abstract double getPerimeter();

    // Concrete method
    @Override
    public String toString() {
        return "Color: " + color + ", Filled: " + filled;
    }
}
