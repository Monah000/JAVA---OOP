package ru.student.company;

public class Employee {
    private final String name;
    private Department department;

    public Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Department getDepartment() {
        return department;
    }

    /** Переводит сотрудника в отдел (null - уволить из отдела). Согласует обе стороны связи. */
    public void setDepartment(Department newDepartment) {
        if (newDepartment == department) {
            return;
        }
        Department old = department;
        department = newDepartment;
        if (old != null) {
            old.removeEmployee(this);      // начальник, покинувший отдел, перестаёт им быть
        }
        if (newDepartment != null) {
            newDepartment.addEmployee(this);
        }
    }

    @Override
    public String toString() {
        if (department == null) {
            return name + " не работает ни в одном отделе";
        }
        String dept = department.getName() == null ? "(без названия)" : department.getName();
        Employee head = department.getHead();
        if (head == this) {
            return name + " начальник отдела " + dept;
        }
        if (head == null) {
            return name + " работает в отделе " + dept + ", начальник не назначен";
        }
        return name + " работает в отделе " + dept + ", начальник которого " + head.name;
    }
}
