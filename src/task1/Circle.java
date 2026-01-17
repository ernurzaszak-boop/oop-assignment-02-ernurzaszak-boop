package task1;

public class Circle extends Shape {

    private double rValue;

    public Circle() {
        super("Green", false);
    }

    public Circle(String color, boolean filled, double rValue) {
        super(color, filled);
        this.rValue = rValue;
    }

    public double getR() {
        return rValue;
    }

    public void setR(double rValue) {
        this.rValue = rValue;
    }

    public double getArea() {
        return Math.PI * rValue * rValue;
    }

    public double getPerimeter() {
        return 2 * Math.PI * rValue;
    }

    @Override
    public String toString() {
        return "Circle{" +
                "radius=" + rValue +
                '}';
    }

    @Override
    public String getType() {
        return "Circle";
    }
}
