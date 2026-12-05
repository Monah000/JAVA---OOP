package ru.student.company;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Department {
    private final String name;
    private final List<Employee> employees = new ArrayList<>();
    private Employee head;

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

    /** Добавляет сотрудника (при необходимости переводя из другого отдела). Никогда не бросает исключений. */
    public void addEmployee(Employee e) {
        if (e == null || employees.contains(e)) {
            return;
        }
        employees.add(e);
        e.setDepartment(this);
    }

    public void removeEmployee(Employee e) {
        if (e == null || !employees.remove(e)) {
            return;
        }
        if (head == e) {
            head = null;
        }
        if (e.getDepartment() == this) {
            e.setDepartment(null);
        }
    }

    /** Назначает начальника; если он из другого отдела (или без отдела) - переводит его сюда. */
    public void setHead(Employee e) {
        if (e == null) {
            head = null;
            return;
        }
        addEmployee(e);
        head = e;
    }
}
