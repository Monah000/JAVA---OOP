public class Fraction {
    private final int numerator;
    private final int denominator;

    public Fraction(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Знаменатель не может быть нулём");
        }
        this.numerator = numerator;
        this.denominator = denominator;
    }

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

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }
}
