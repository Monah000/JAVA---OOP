package ru.student.people;

import java.util.Arrays;
import java.util.function.IntPredicate;

public class Student {
    private final String name;
    private final IntPredicate rule;
    private int[] grades = new int[0];

    /** Правило корректности оценки не указано - допустимы любые оценки. */
    public Student(String name, int... grades) {
        this(name, g -> true, grades);
    }

    public Student(String name, IntPredicate rule, int... grades) {
        if (rule == null) {
            throw new IllegalArgumentException("Правило проверки не может быть null");
        }
        this.name = name;
        this.rule = rule;
        if (grades != null) {
            for (int g : grades) {
                addGrade(g);
            }
        }
    }

    public void addGrade(int grade) {
        if (!rule.test(grade)) {
            throw new IllegalArgumentException("Недопустимая оценка: " + grade);
        }
        grades = Arrays.copyOf(grades, grades.length + 1);
        grades[grades.length - 1] = grade;
    }

    public int[] getGrades() {
        return grades.clone();
    }

    public String getName() {
        return name;
    }

    public double getAverage() {
        if (grades.length == 0) {
            return 0;
        }
        int sum = 0;
        for (int g : grades) {
            sum += g;
        }
        return (double) sum / grades.length;
    }

    public boolean isExcellent() {
        if (grades.length == 0) {
            return false;
        }
        for (int g : grades) {
            if (g != 5) {
                return false;
            }
        }
        return true;
    }

    @Override
    public String toString() {
        return name + ": " + Arrays.toString(grades);
    }
}
