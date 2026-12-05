package ru.student.company;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Department {
    private final String name;
    final List<Employee> employees = new ArrayList<>();   // package-private
    Employee head;                                        // package-private

    public Department(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Employee getHead() {
        return head;
    }

    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(new ArrayList<>(employees));
    }

    public void addEmployee(Employee e) {
        if (e != null) {
            join(e);
        }
    }

    public void removeEmployee(Employee e) {
        if (e != null) {
            leave(e);
        }
    }

    /** Классы пакета работают с полями друг друга напрямую - без цепочек взаимных вызовов. */
    void join(Employee e) {
        if (e.department == this) {
            return;
        }
        if (e.department != null) {
            e.department.leave(e);
        }
        e.department = this;
        employees.add(e);
    }

    void leave(Employee e) {
        if (e.department != this) {
            return;
        }
        employees.remove(e);
        e.department = null;
        if (head == e) {
            head = null;
        }
    }

    public void setHead(Employee e) {
        if (e == null) {
            head = null;
            return;
        }
        join(e);
        head = e;
    }
}
