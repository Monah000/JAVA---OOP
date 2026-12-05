public class Main {
    public static void main(String[] args) {
        Fraction f = new Fraction(1, 2);
        System.out.println(f.sum(new Fraction(1, 3)));

        // Класс Fraction объявлен final, поэтому подвид, позволяющий менять состояние, создать невозможно.
        // Следующий код не компилируется (error: cannot inherit from final Fraction):
        //
        //   class MutableFraction extends Fraction {
        //       int n;
        //       MutableFraction(int n, int d) { super(n, d); this.n = n; }
        //   }
        System.out.println("Fraction - final: наследоваться от него нельзя, поля final: изменить дробь нельзя.");
    }
}
