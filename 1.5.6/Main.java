public class Main {
    public static void main(String[] args) {
        Student vasya = new Student("Вася", 3, 4, 5, 4);
        Student petya = new Student("Петя", 5, 5, 5, 5);
        Student maxim = new Student("Максим");

        for (Student s : new Student[]{vasya, petya, maxim}) {
            System.out.println(s + ": средний балл " + s.getAverage() + ", отличник: " + s.isExcellent());
        }
    }
}
