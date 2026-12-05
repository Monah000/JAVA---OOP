package ru.student.main;

import ru.student.animals.Cat;
import ru.student.company.Department;
import ru.student.company.Employee;
import ru.student.geometry.Line;
import ru.student.geometry.Point;
import ru.student.math.Fraction;
import ru.student.people.Name;
import ru.student.people.Person;
import ru.student.roads.City;
import ru.student.shapes.Circle;
import ru.student.weapons.Gun;

/** Демонстрация: все классы разложены по пакетам и работают как раньше. */
public class Main {
    public static void main(String[] args) {
        System.out.println(new Point(1, 2));
        System.out.println(new Line(0, 0, 3, 4));
        System.out.println(new Circle(1).area());
        System.out.println(new Fraction(2, -4));
        System.out.println(new Person(new Person("Лев"), new Name("Сергей", "Пушкин")));
        new Cat("Барсик").meow();
        new Gun(2, 2).shoot();
        City a = new City("A");
        a.addRoad(new City("B"), 5);
        System.out.println(a);
        Department it = new Department("IT");
        Employee e = new Employee("Козлов");
        it.setHead(e);
        System.out.println(e);
    }
}
