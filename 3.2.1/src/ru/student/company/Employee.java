package ru.student.company;

public class Employee {
    private final String name;
    Department department;          // package-private: доступно Department

    public Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department newDepartment) {
        if (newDepartment == null) {
            if (department != null) {
                department.leave(this);
            }
        } else {
            newDepartment.join(this);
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
