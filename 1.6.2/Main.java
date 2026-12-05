public class Main {
    public static void main(String[] args) {
        System.out.println(new Name("Клеопатра"));
        System.out.println(new Name("Александр", "Пушкин", "Сергеевич"));
        System.out.println(new Name(null, "Пушкин"));

        try {
            new Name(null, "", "   ");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        try {
            new Name(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        // Имя неизменяемо: все поля final, сеттеров нет, String неизменяема.
    }
}
