import task1.Shape;
import task1.Rectangle;
import task1.Circle;
import java.util.Random;

public class TestTask1 {
    public static void main(String[] args) {

        Random rnd = new Random();
        Shape[] arr = new Shape[1 + rnd.nextInt(11)];

        for (int idx = 0; idx < arr.length; idx++) {
            int type = rnd.nextInt(3);

            switch (type) {
                case 0:
                    boolean isFilled = rnd.nextBoolean();
                    String[] clrArr = {"red", "blue", "yellow", "purple", "orange"};
                    String clr = clrArr[rnd.nextInt(clrArr.length)];
                    arr[idx] = new Shape(clr, isFilled);
                    break;

                case 1:
                    boolean cFilled = rnd.nextBoolean();
                    String[] cColors = {"cyan", "magenta", "pink", "brown", "white"};
                    String cClr = cColors[rnd.nextInt(cColors.length)];
                    double r = 1 + rnd.nextDouble();
                    arr[idx] = new Circle(cClr, cFilled, r);
                    break;

                case 2:
                    boolean rFilled = rnd.nextBoolean();
                    String[] rColors = {"black", "white", "gray", "brown", "purple"};
                    String rClr = rColors[rnd.nextInt(rColors.length)];
                    double h = 1 + rnd.nextDouble();
                    double w = 1 + rnd.nextDouble();
                    arr[idx] = new Rectangle(rClr, rFilled, h, w);
                    break;
            }
        }



        for (int i = 0; i < arr.length; i++) {
            if (arr[i].getType().equals("Shape")) {
                System.out.println("Shape color is " + arr[i].getColor());
            } else if (arr[i].getType().equals("Rectangle")) {
                Rectangle rec = (Rectangle) arr[i];
                System.out.println("Perimeter of Rectangle: " + rec.getPerimeter());
            } else if (arr[i].getType().equals("Circle")) {
                Circle cir = (Circle) arr[i];
                System.out.println("Area of Circle: " + cir.getArea());
            }
        }
    }
}
