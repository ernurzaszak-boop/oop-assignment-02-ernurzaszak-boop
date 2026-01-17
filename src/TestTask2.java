import task2.PlanarShape;
import task2.Rectangle;
import task2.Circle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.util.Comparator;

class PerimeterComparator implements Comparator<PlanarShape> {
    @Override
    public int compare(PlanarShape a, PlanarShape b) {
        return Double.compare(a.getPerimeter(), b.getPerimeter());
    }
}

class DistanceComparator implements Comparator<PlanarShape> {

    private double dist(PlanarShape p) {
        double xVal = p.getX();
        double yVal = p.getY();
        return Math.sqrt(xVal * xVal + yVal * yVal);
    }

    @Override
    public int compare(PlanarShape a, PlanarShape b) {
        return Double.compare(dist(a), dist(b));
    }
}

public class TestTask2 {
    public static void main(String[] args) {

        Random rnd = new Random();
        ArrayList<PlanarShape> list = new ArrayList<>();

        int total = 10;
        String[] clr = {"Red","Blue","Green","Yellow","Purple","Brown","White","Pink"};

        for (int i = 0; i < total / 2; i++) {
            double w = 1 + rnd.nextDouble(20);
            double h = 1 + rnd.nextDouble(20);
            list.add(new Rectangle(
                    clr[rnd.nextInt(7)],
                    rnd.nextBoolean(),
                    rnd.nextDouble(10),
                    rnd.nextDouble(10),
                    w, h
            ));
        }

        for (int i = 0; i < total / 2; i++) {
            double r = 1 + rnd.nextDouble(20);
            list.add(new Circle(
                    clr[rnd.nextInt(7)],
                    rnd.nextBoolean(),
                    rnd.nextDouble(10),
                    rnd.nextDouble(10),
                    r
            ));
        }

        list.sort(new DistanceComparator());

        for (int i = 0; i < total; i++) {
            System.out.println("Point(" + list.get(i).getX() + ";" + list.get(i).getY() + ")");
        }

        PlanarShape maxShape = Collections.max(list, new PerimeterComparator());
        PlanarShape minShape = Collections.min(list, new PerimeterComparator());

        System.out.println(maxShape.getPerimeter());
        System.out.println(minShape.getPerimeter());
    }
}
