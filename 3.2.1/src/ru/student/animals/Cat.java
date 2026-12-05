package ru.student.animals;

public class Cat implements Meowable {
    private final String name;

    public Cat(String name) {
        this.name = name;
    }

    @Override
    public void meow() {
        meow(1);
    }

    public void meow(int times) {
        StringBuilder sb = new StringBuilder(name).append(": ");
        for (int i = 0; i < times; i++) {
            if (i > 0) sb.append('-');
            sb.append("мяу");
        }
        System.out.println(sb.append('!'));
    }

    @Override
    public String toString() {
        return "кот: " + name;
    }
}
