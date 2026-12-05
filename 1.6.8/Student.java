import java.util.Arrays;

public class Student {
    private static final int MIN_GRADE = 2;
    private static final int MAX_GRADE = 5;

    private final String name;
    private int[] grades = new int[0];

    public Student(String name, int... grades) {
        this.name = name;
        if (grades != null) {
            for (int g : grades) {
                addGrade(g);
            }
        }
    }

    public void addGrade(int grade) {
        if (grade < MIN_GRADE || grade > MAX_GRADE) {
            throw new IllegalArgumentException("Оценка должна быть от " + MIN_GRADE + " до " + MAX_GRADE + ", получено: " + grade);
        }
        grades = Arrays.copyOf(grades, grades.length + 1);
        grades[grades.length - 1] = grade;
    }

    /** Возвращается копия, поэтому изменить оценки через неё нельзя. */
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
