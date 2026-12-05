package ru.student.math;

public class Calc {
    private Calc() { }

    /** Сумма любых чисел (Integer, Double, Дробь, BigInteger...) в вещественной форме. */
    public static double sum(Number... numbers) {
        double result = 0;
        for (Number n : numbers) {
            result += n.doubleValue();
        }
        return result;
    }
}
