public class Main {
    public static void main(String[] args) {
        Bird[] birds = {new Sparrow(), new Cuckoo(), new Parrot("Попка дурак")};
        for (Bird b : birds) {
            System.out.print(b.getClass().getSimpleName() + ": ");
            b.sing();
        }
    }
}
