public class Main {
    public static void main(String[] args) {
        System.out.println(new House(1));
        System.out.println(new House(5));
        System.out.println(new House(23));
        System.out.println(new House(11));
        for (int bad : new int[]{0, -3}) {
            try {
                new House(bad);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка для " + bad + ": " + e.getMessage());
            }
        }
    }
}
