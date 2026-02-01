package task2;

import task1.Shape;

public abstract class PlanarShape extends Shape {

    private double xPos;
    private double yPos;

    public PlanarShape() {
        super();
        this.xPos = 0.0;
        this.yPos = 0.0;
    }

    public PlanarShape(String color, boolean filled, double xPos, double yPos) {
        super(color, filled);
        this.xPos = xPos;
        this.yPos = yPos;
    }

    public void setX(double xPos) {
        this.xPos = xPos;
    }

    public void setY(double yPos) {
        this.yPos = yPos;
    }

    public double getX() {
        return xPos;
    }

    public double getY() {
        return yPos;
    }

    public abstract double getArea();
    public abstract double getPerimeter();

    @Override
    public String toString() {
        return "PlanarShape{" + "color:" + getColor() + ", filled:" + getFilled() + ",Created:" + getDateCreated() +
                ", x=" + xPos +
                ", y=" + yPos +
                '}';
    }

    @Override
    public String getType() {
        return "PlanarShape";
    }
}
