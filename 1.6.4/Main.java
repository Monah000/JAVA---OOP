public class Main {
    public static void main(String[] args) {
        System.out.println(new Fraction(1, -2));     // -1/2
        System.out.println(new Fraction(-3, -6));    // 1/2
        System.out.println(new Fraction(4, 8));      // 1/2
        System.out.println(new Fraction(0, -5));     // 0/1

        Fraction a = new Fraction(1, 2);
        Fraction b = new Fraction(-1, 3);
        System.out.println(a + " + " + b + " = " + a.sum(b));
        System.out.println(a + " * " + b + " = " + a.mult(b));
        System.out.println(a + " / " + b + " = " + a.div(b));
        System.out.println(a + " - 1 = " + a.minus(1));
        System.out.println("a и b не изменились: " + a + ", " + b);

        try {
            new Fraction(1, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
