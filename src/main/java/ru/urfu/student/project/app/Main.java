package ru.urfu.student.project.app;

import ru.urfu.student.project.model.*;
import ru.urfu.student.project.service.EmployeeService;
import ru.urfu.student.project.exception.*;

public class Main {
    public static void main(String[] args) {

        CompanySettings settings = new CompanySettings("УрФУ-Софт", 30, "Екатеринбург");
        EmployeeService service = new EmployeeService(settings);

        // обычный сценарий
        service.addEmployee(new Developer("Иванов", 80000, 2019, Position.MIDDLE, "Java"));
        service.addEmployee(new Developer("Петров", 60000, 2021, Position.JUNIOR, "Python"));
        service.addEmployee(new Manager("Сидорова", 100000, 2015, Position.SENIOR, 5));
        service.addEmployee(new Manager("Козлов", 120000, 2010, Position.LEAD, 12));

        service.printReport();
        System.out.println("\nобщий фонд бонусов: " + service.totalBonus());

        // === Демонстрация 1: стандартное исключение ===
        System.out.println("\n-- тест IndexOutOfBoundsException --");
        try {
            Employee e = service.getByIndex(10);  // индекса 10 нет, сотрудников 4
            System.out.println(e);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("ошибка: " + ex.getMessage());
            System.out.println("сотрудников в списке: " + service.getStaffCount());
        }

        // === Демонстрация 2: проверяемое исключение ===
        System.out.println("\n-- тест EmployeeNotFoundException --");
        try {
            Employee found = service.findByFio("Несуществующий");
            System.out.println("найден: " + found);
        } catch (EmployeeNotFoundException ex) {
            System.out.println("ошибка: " + ex.getMessage());
        }

        // успешный поиск
        try {
            Employee found = service.findByFio("Иванов");
            System.out.println("найден: " + found.getInfo());
        } catch (EmployeeNotFoundException ex) {
            System.out.println(ex.getMessage());
        }

        // === Демонстрация 3: непроверяемое исключение ===
        System.out.println("\n-- тест InvalidSalaryException --");
        try {
            // з/п 10000 меньше минимума 30000
            service.addEmployee(new Developer("Тестовый", 10000, 2024, Position.JUNIOR, "C++"));
        } catch (InvalidSalaryException ex) {
            System.out.println("ошибка: " + ex.getMessage());
            System.out.println("попытка установить з/п: " + ex.getSalary());
            System.out.println("допустимо: " + ex.getMinSalary() + " - " + ex.getMaxSalary());
        }

        // ещё один тест - слишком большая з/п
        try {
            service.addEmployee(new Manager("Босс", 1000000, 2000, Position.LEAD, 100));
        } catch (InvalidSalaryException ex) {
            System.out.println("ошибка: " + ex.getMessage());
        }

        // сравнение record
        CompanySettings s1 = new CompanySettings("Бета", 20, "Москва");
        CompanySettings s2 = new CompanySettings("Альфа", 25, "СПб");
        System.out.println("\nсравнение record: " + s1.compareTo(s2));
    }
}