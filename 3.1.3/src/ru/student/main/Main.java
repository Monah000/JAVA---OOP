package ru.student.main;

import java.math.BigInteger;

import ru.student.math.Calc;
import ru.student.math.Fraction;

public class Main {
    public static void main(String[] args) {
        double result = Calc.sum(7, new Fraction(11, 3), 3.21, new BigInteger("12345678912345678912"));
        System.out.println("7 + 11/3 + 3.21 + 12345678912345678912 = " + result);
    }
}
