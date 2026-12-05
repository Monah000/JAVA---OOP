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

        for (Employee e : new Employee[]{petrov, kozlov, sidorov}) {
            System.out.println(e);
        }
        System.out.println("Сотрудников в отделе: " + it.getEmployees().size());

        // Начальник из другого отдела автоматически переводится в этот
        Department hr = new Department("HR");
        Employee ivanova = new Employee("Иванова");
        hr.setHead(ivanova);
        it.setHead(ivanova);
        System.out.println(ivanova);
        System.out.println("Начальник HR после ухода Ивановой: " + hr.getHead());
        System.out.println(kozlov);

        // Начальник уходит из отдела - должность освобождается
        ivanova.setDepartment(null);
        System.out.println(ivanova + "; начальник IT: " + it.getHead());
        System.out.println("Неправильные вызовы исключений не бросают:");
        it.setHead(null);
        it.addEmployee(null);
        it.removeEmployee(new Employee("Чужой"));
        System.out.println(petrov);
    }
}
