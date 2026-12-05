package ru.student.main;

import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

public class Main {
    /** Возводит число из строки x в степень из строки y; используются короткие имена статических методов. */
    static double power(String x, String y) {
        return pow(parseInt(x), parseInt(y));
    }

    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Параметры не заданы, используются 2 и 10 (запуск: java ... Main X Y)");
            args = new String[]{"2", "10"};
        }
        System.out.println(args[0] + " ^ " + args[1] + " = " + power(args[0], args[1]));
    }
}
