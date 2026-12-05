package ru.student.animals;

/** Произвольный класс, умеющий мяукать. */
public class Robot implements Meowable {
    @Override
    public void meow() {
        System.out.println("Робот: мяу.exe");
    }
}
