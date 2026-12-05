import java.util.Arrays;

public class Student {
    private String name;
    private int[] grades;

    public Student(String name, int... grades) {
        this.name = name;
        this.grades = grades == null ? new int[0] : grades.clone();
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

    /** Отличник: есть хотя бы одна оценка и все оценки равны 5. */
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
