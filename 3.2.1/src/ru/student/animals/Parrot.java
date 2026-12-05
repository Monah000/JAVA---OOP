package ru.student.animals;

import java.util.Random;

public class Parrot extends Bird {
    private final String text;
    private final Random random = new Random();

    public Parrot(String text) {
        if (text == null || text.isEmpty()) {
            throw new IllegalArgumentException("Попугаю нужен непустой текст");
        }
        this.text = text;
    }

    @Override
    public void sing() {
        int n = 1 + random.nextInt(text.length());   // от 1 до всех символов
        System.out.println(text.substring(0, n));
    }
}
