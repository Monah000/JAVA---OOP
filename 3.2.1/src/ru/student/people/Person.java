package ru.student.people;

public class Person {
    private final Name name;
    private final Person father;

    // Единственный конструктор с присвоением; остальные делегируют ему.
    public Person(Person father, Name name) {
        if (name == null) {
            throw new IllegalArgumentException("Имя не может быть null");
        }
        this.father = father;
        this.name = name;
    }

    public Person(Person father, String firstName) {
        this(father, new Name(firstName));
    }

    public Person(Name name) {
        this(null, name);
    }

    public Person(String firstName) {
        this(null, new Name(firstName));
    }

    /** Отца можно получить, но нельзя изменить. */
    public Person getFather() {
        return father;
    }

    /** Name неизменяем, поэтому его безопасно отдавать наружу. */
    public Name getName() {
        return name;
    }

    public String getFirstName() {
        return name.getFirstName();
    }

    /** Своё отчество, а если не задано - образованное от имени отца. */
    public String getPatronymic() {
        if (name.getPatronymic() != null) {
            return name.getPatronymic();
        }
        if (father != null && father.getFirstName() != null) {
            return patronymicFrom(father.getFirstName());
        }
        return null;
    }

    /** Своя фамилия, а если не задана - фамилия ближайшего предка, у которого она есть. */
    public String getLastName() {
        for (Person p = this; p != null; p = p.father) {
            if (p.name.getLastName() != null) {
                return p.name.getLastName();
            }
        }
        return null;
    }

    private static String patronymicFrom(String fatherName) {
        if (fatherName.equals("Лев")) {
            return "Львович";
        }
        if (fatherName.endsWith("й") || fatherName.endsWith("ь")) {
            return fatherName.substring(0, fatherName.length() - 1) + "евич";
        }
        return fatherName + "ович";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (String part : new String[]{getLastName(), getFirstName(), getPatronymic()}) {
            if (part != null) {
                if (sb.length() > 0) sb.append(' ');
                sb.append(part);
            }
        }
        return sb.toString();
    }
}
