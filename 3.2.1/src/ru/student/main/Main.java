package ru.student.main;

import ru.student.company.Department;
import ru.student.company.Employee;

public class Main {
    public static void main(String[] args) {
        Department it = new Department("IT");
        Employee petrov = new Employee("Петров");
        Employee kozlov = new Employee("Козлов");
        Employee sidorov = new Employee("Сидоров");

        it.addEmployee(petrov);
        it.addEmployee(kozlov);
        sidorov.setDepartment(it);
        it.setHead(kozlov);

        System.out.println(petrov);
        System.out.println(kozlov);
        System.out.println(sidorov);

        Department hr = new Department("HR");
        Employee ivanova = new Employee("Иванова");
        hr.setHead(ivanova);
        it.setHead(ivanova);                          // автоматически переводится в IT
        System.out.println(ivanova);
        System.out.println("Начальник HR: " + hr.getHead());
        ivanova.setDepartment(null);
        System.out.println("Начальник IT после ухода Ивановой: " + it.getHead());
        System.out.println("Сотрудников в IT: " + it.getEmployees().size());
    }
}
