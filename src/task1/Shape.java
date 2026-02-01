package task1;

public class Shape {

    private String clr;
    private boolean isFilled;
    private java.util.Date createdAt;

    public Shape() {
        this.clr = "Black";
        this.isFilled = false;
        this.createdAt = new java.util.Date();
    }

    public Shape(String clr, boolean isFilled) {
        this.clr = clr;
        this.isFilled = isFilled;
        this.createdAt = new java.util.Date();
    }

    public String getColor() {
        return clr;
    }

    public void setColor(String clr) {
        this.clr = clr;
    }

    public boolean getFilled() {
        return isFilled;
    }

    public void setFilled(boolean isFilled) {
        this.isFilled = isFilled;
    }

    public java.util.Date getDateCreated() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "Shape{" +
                "color='" + clr + '\'' +
                ", filled=" + isFilled +
                ", dataCreated=" + createdAt +
                '}';
    }

    public String getType() {
        return "Shape";
    }
}
