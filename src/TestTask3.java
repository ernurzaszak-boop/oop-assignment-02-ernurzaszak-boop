import task3.Rational;

import java.util.Random;

public class TestTask3 {
    public static void main(String[] args) {

        Random rnd = new Random();
        Rational[] arr = new Rational[100];

        for (int i = 0; i < 100; i++) {
            int num = 1 + rnd.nextInt(15);
            int den = 1 + rnd.nextInt(15);
            arr[i] = new Rational(num, den);
        }

        sortRationals(arr);

        Rational totalSum = new Rational();
        Rational totalProduct = new Rational(1, 1);

        for (int i = 0; i < 100; i++) {
            totalSum = totalSum.add(arr[i]);
            totalProduct = totalProduct.multiply(arr[i]);
            System.out.println(arr[i]);
        }

        System.out.println("Sum:" + totalSum);
        System.out.println("Product:" + totalProduct);
        System.out.println("largest and smallest rationals: " + arr[99] + " " + arr[0]);
        System.out.println("Difference between largest and smallest rationals: " + arr[99].subtract(arr[0]) +
                "\nDivision between largest and smallest rationals: " + arr[99].divide(arr[0]));
    }

    public static void sortRationals(Rational[] arr) {
        int len = arr.length;
        for (int i = 0; i < len; i++) {
            for (int j = 0; j < len - i - 1; j++) {
                if (arr[j].compareTo(arr[j + 1]) > 0) {
                    Rational tmp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = tmp;
                }
            }
        }
    }
}
