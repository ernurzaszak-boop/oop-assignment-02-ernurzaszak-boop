package task2;

public class Rectangle extends PlanarShape {

    private double hVal;
    private double wVal;

    public Rectangle() {
        super();
        this.hVal = 0.0;
        this.wVal = 0.0;
    }

    public Rectangle(String color, boolean filled, double xPos, double yPos, double hVal, double wVal) {
        super(color, filled, xPos, yPos);
        this.hVal = hVal;
        this.wVal = wVal;
    }

    public void setHeight(double hVal) {
        this.hVal = hVal;
    }

    public void setWidth(double wVal) {
        this.wVal = wVal;
    }

    public double getHeight() {
        return hVal;
    }

    public double getWidth() {
        return wVal;
    }

    @Override
    public double getArea() {
        return wVal * hVal;
    }

    @Override
    public double getPerimeter() {
        return wVal * 2 + hVal * 2;
    }

    @Override
    public String toString() {
        return "Color:" + getColor() + ", Filled:" + getFilled() + ", Created:" + getDateCreated() +
                ", Center of Rectangle:" + getX() + "," + getY() +
                "\n Width:" + getWidth() +
                "\n Height:" + getHeight();
    }

    @Override
    public String getType() {
        return "Rectangle";
    }
}