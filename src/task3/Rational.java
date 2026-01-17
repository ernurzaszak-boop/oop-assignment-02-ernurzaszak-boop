package task3;

import java.lang.Number;

public class Rational extends Number implements Comparable<Rational> {

    private long num;

    private long den;



    public Rational() {
        num = 0;
        den = 1;
    }



    public Rational(long num) {
        this.num = num;
        this.den = 1;
    }



    private static long gcd(long aVal, long bVal) {
        while (bVal != 0) {
            long tmp = bVal;
            bVal = aVal % bVal;
            aVal = tmp;
        }
        return aVal;
    }



    public Rational(long num, long den) {
        if (den == 0) {
            throw new IllegalArgumentException("Denominator cannot be zero");
        }
        long g = gcd(Math.abs(num), Math.abs(den));
        this.num = num / g;
        this.den = den / g;
        if (this.den < 0) {
            this.num = -this.num;
            this.den = -this.den;
        }
    }


    public long getDenominator() {
        return den;
    }


    public long getNumerator() {
        return num;
    }


    public void setDenominator(long den) {
        this.den = den;
    }


    public void setNumerator(long num) {
        this.num = num;
    }


    public Rational add(Rational other) {
        long n = this.num * other.den + other.num * this.den;
        long d = this.den * other.den;
        return new Rational(n, d);
    }


    public Rational subtract(Rational other) {
        long n = this.num * other.den - other.num * this.den;
        long d = this.den * other.den;
        return new Rational(n, d);
    }


    public Rational multiply(Rational other) {
        long n = this.num * other.num;
        long d = this.den * other.den;
        return new Rational(n, d);
    }


    public Rational divide(Rational other) {
        if (other.num == 0) {
            throw new ArithmeticException("Division by zero rational number");
        }
        long n = this.num * other.den;
        long d = this.den * other.num;
        return new Rational(n, d);
    }


    @Override
    public double doubleValue() {
        return (double) num / (double) den;
    }


    @Override
    public int intValue() {
        return (int) doubleValue();
    }


    @Override
    public long longValue() {
        return (long) doubleValue();
    }


    @Override
    public float floatValue() {
        return (float) num / (float) den;
    }


    @Override
    public int compareTo(Rational other) {
        double v1 = this.doubleValue();
        double v2 = other.doubleValue();
        return Double.compare(v1, v2);
    }


    @Override
    public String toString() {
        return num + "/" + den;
    }
}
