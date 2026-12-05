package ru.student.animals;

public class Chorus {
    private Chorus() { }

    /** Вызывает мяуканье у каждого переданного объекта. */
    public static void meowAll(Meowable... meowables) {
        for (Meowable m : meowables) {
            m.meow();
        }
    }
}
