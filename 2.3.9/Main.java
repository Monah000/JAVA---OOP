public class Main {
    public static void main(String[] args) {
        Student vasya = new Student("Вася", g -> g == 0 || g == 1, 1, 0, 1);
        Student petya = new Student("Петя", g -> g % 2 == 0, 2, 4, 10);
        Student any = new Student("Без правил", 7, -3, 100);   // правила нет - допустимо всё

        System.out.println(vasya);
        System.out.println(petya);
        System.out.println(any);

        try {
            vasya.addGrade(2);
        } catch (IllegalArgumentException e) {
            System.out.println("Вася: " + e.getMessage());
        }
        try {
            petya.addGrade(3);
        } catch (IllegalArgumentException e) {
            System.out.println("Петя: " + e.getMessage());
        }
    }
}
