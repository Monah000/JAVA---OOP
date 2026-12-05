package ru.student.animals;

public class Aviary {
    private Aviary() { }

    /** Вызывает пение у каждой переданной птицы. */
    public static void singAll(Bird... birds) {
        for (Bird b : birds) {
            b.sing();
        }
    }
}
