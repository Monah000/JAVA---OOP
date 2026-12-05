package ru.student.people;

/** Имя человека. Неизменяемо; хотя бы одна часть обязана быть задана. */
public final class Name {
    private final String firstName;
    private final String lastName;
    private final String patronymic;

    public Name(String firstName) {
        this(firstName, null, null);
    }

    public Name(String firstName, String lastName) {
        this(firstName, lastName, null);
    }

    public Name(String firstName, String lastName, String patronymic) {
        this.firstName = normalize(firstName);
        this.lastName = normalize(lastName);
        this.patronymic = normalize(patronymic);
        if (this.firstName == null && this.lastName == null && this.patronymic == null) {
            throw new IllegalArgumentException("Хотя бы одна часть имени должна быть задана");
        }
    }

    private static String normalize(String s) {
        return (s == null || s.trim().isEmpty()) ? null : s.trim();
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getPatronymic() { return patronymic; }

    /** Фамилия Имя Отчество; незаданные части пропускаются. */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (String part : new String[]{lastName, firstName, patronymic}) {
            if (part != null) {
                if (sb.length() > 0) sb.append(' ');
                sb.append(part);
            }
        }
        return sb.toString();
    }
}
