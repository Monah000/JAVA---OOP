public class Main {
    public static void main(String[] args) {
        Number n = new Fraction(7, 2);
        System.out.println(n + ": int " + n.intValue() + ", long " + n.longValue()
                + ", float " + n.floatValue() + ", double " + n.doubleValue());
        Fraction neg = new Fraction(-1, 3);
        System.out.println(neg + " = " + neg.doubleValue());
    }
}
