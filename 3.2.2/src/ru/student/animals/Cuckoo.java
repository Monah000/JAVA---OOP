package ru.student.animals;

import java.util.Random;

public class Cuckoo extends Bird {
    private final Random random = new Random();

    @Override
    public void sing() {
        int times = 1 + random.nextInt(10);   // от 1 до 10
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < times; i++) {
            if (i > 0) sb.append(' ');
            sb.append("ку-ку");
        }
        System.out.println(sb);
    }
}
