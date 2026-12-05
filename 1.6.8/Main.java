import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Student vasya = new Student("Вася", 3, 4, 5);
        vasya.addGrade(2);
        System.out.println(vasya);

        try {
            vasya.addGrade(6);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        try {
            new Student("Петя", 5, 1);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        int[] grades = vasya.getGrades();      // копия
        grades[0] = 100;
        System.out.println("После правки копии: " + Arrays.toString(vasya.getGrades()));

        int[] source = {5, 5};
        Student kolya = new Student("Коля", source);
        source[0] = -1;                        // исходный массив не влияет
        System.out.println(kolya);
    }
}
