public class Main {
    public static void main(String[] args) {
        Fraction f1 = new Fraction(1, 3);
        Fraction f2 = new Fraction(2, 3);
        Fraction f3 = new Fraction(3, 4);

        System.out.println(f1 + " + " + f2 + " = " + f1.sum(f2));
        System.out.println(f1 + " - " + f2 + " = " + f1.minus(f2));
        System.out.println(f1 + " * " + f2 + " = " + f1.mult(f2));
        System.out.println(f1 + " / " + f2 + " = " + f1.div(f2));
        System.out.println(f1 + " + 2 = " + f1.sum(2));
        System.out.println(f1 + " - 2 = " + f1.minus(2));
        System.out.println(f1 + " * 2 = " + f1.mult(2));
        System.out.println(f1 + " / 2 = " + f1.div(2));

        // исходные дроби не меняются
        System.out.println("f1.sum(f2).div(f3).minus(5) = " + f1.sum(f2).div(f3).minus(5));
        System.out.println("f1 = " + f1 + ", f2 = " + f2 + ", f3 = " + f3);
    }
}
