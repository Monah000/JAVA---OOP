public class Main {
    public static void main(String[] args) {
        System.out.println("2 + 3/5 + 2.3 = " + Calc.sum(2, new Fraction(3, 5), 2.3));
        System.out.println("3.6 + 49/12 + 3 + 3/2 = " + Calc.sum(3.6, new Fraction(49, 12), 3, new Fraction(3, 2)));
        System.out.println("1/3 + 1 = " + Calc.sum(new Fraction(1, 3), 1));
    }
}
