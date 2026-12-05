package ru.student.math;

/** Неизменяемая дробь. Знаменатель всегда положителен, дробь всегда сокращена. */
public final class Fraction extends Number {
    private final int numerator;
    private final int denominator;

    public Fraction(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Знаменатель не может быть нулём");
        }
        if (denominator < 0) {          // знак переносим в числитель
            numerator = -numerator;
            denominator = -denominator;
        }
        int g = gcd(Math.abs(numerator), denominator);
        this.numerator = numerator / g;
        this.denominator = denominator / g;
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a == 0 ? 1 : a;
    }

    public int getNumerator() { return numerator; }
    public int getDenominator() { return denominator; }

    public Fraction sum(Fraction o) { return new Fraction(numerator * o.denominator + o.numerator * denominator, denominator * o.denominator); }
    public Fraction sum(int k) { return sum(new Fraction(k, 1)); }

    public Fraction minus(Fraction o) { return new Fraction(numerator * o.denominator - o.numerator * denominator, denominator * o.denominator); }
    public Fraction minus(int k) { return minus(new Fraction(k, 1)); }

    public Fraction mult(Fraction o) { return new Fraction(numerator * o.numerator, denominator * o.denominator); }
    public Fraction mult(int k) { return mult(new Fraction(k, 1)); }

    public Fraction div(Fraction o) {
        if (o.numerator == 0) {
            throw new ArithmeticException("Деление на нулевую дробь");
        }
        return new Fraction(numerator * o.denominator, denominator * o.numerator);
    }
    public Fraction div(int k) { return div(new Fraction(k, 1)); }

    @Override public int intValue() { return numerator / denominator; }
    @Override public long longValue() { return numerator / denominator; }
    @Override public float floatValue() { return (float) numerator / denominator; }
    @Override public double doubleValue() { return (double) numerator / denominator; }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }
}
