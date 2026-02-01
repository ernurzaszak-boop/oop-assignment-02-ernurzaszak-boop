package task2;

public class Circle extends PlanarShape {

    private double r;

    public Circle() {
        super();
        this.r = 1.0;
    }

    public Circle(String color, boolean filled, double xCoord, double yCoord, double r) {
        super(color, filled, xCoord, yCoord);
        this.r = r;
    }

    public double getR() {
        return r;
    }

    public void setR(double r) {
        this.r = r;
    }

    @Override
    public double getArea() {
        return Math.PI * r * r;
    }

    @Override
    public double getPerimeter() {
        return Math.PI * 2 * r;
    }

    @Override
    public String toString() {
        return "Color:" + getColor() + ", Filled:" + getFilled() + ", Created:" + getDateCreated() +
                ", Center of Circle:" + getX() + ", " + getY() +
                ", Radius: " + r;
    }

    @Override
    public String getType() {
        return "Circle";
    }
}
