public class Main {
    public static void main(String[] args) {
        Person lev = new Person("Лев");
        Person sergey = new Person(lev, new Name("Сергей", "Пушкин"));
        Person alexander = new Person(sergey, "Александр");

        for (Person p : new Person[]{lev, sergey, alexander}) {
            System.out.println(p);
            System.out.println("  имя: " + p.getFirstName()
                    + ", отчество: " + p.getPatronymic()
                    + ", фамилия: " + p.getLastName());
        }
    }
}
