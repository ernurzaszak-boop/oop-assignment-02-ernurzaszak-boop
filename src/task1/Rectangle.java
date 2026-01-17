package task1;

public class Rectangle extends Shape {

    private double w;
    private double h;

    public void setH(double h) {
        this.h = h;
    }

    public void setW(double w) {
        this.w = w;
    }

    public double getH() {
        return h;
    }

    public double getW() {
        return w;
    }

    public Rectangle() {
        super("Black", false);
    }

    public Rectangle(String color, boolean filled, double h, double w) {
        super(color, filled);
        this.h = h;
        this.w = w;
    }

    public double getArea() {
        return w * h;
    }

    public double getPerimeter() {
        return 2 * w + 2 * h;
    }

    @Override
    public String toString() {
        return "Rectangle{" +
                "width=" + w +
                ", height=" + h +
                '}';
    }

    @Override
    public String getType() {
        return "Rectangle";
    }
}