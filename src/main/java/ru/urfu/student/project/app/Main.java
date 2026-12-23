package ru.urfu.student.project.app;

import ru.urfu.student.project.model.*;
import ru.urfu.student.project.service.EmployeeService;
import ru.urfu.student.project.service.JsonStorage;
import ru.urfu.student.project.exception.*;

import java.io.IOException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        CompanySettings settings = new CompanySettings("УрФУ-Софт", 30, "Екатеринбург");
        EmployeeService service = new EmployeeService(settings);
        JsonStorage storage = new JsonStorage("employees.json");

        ArrayList<Employee> loaded = storage.load();
        if (storage.hasLoadFailed()) {
            System.err.println("Файл employees.json оставлен без изменений.");
            return;
        }

        if (loaded.isEmpty()) {
            System.out.println("файл пустой, создаём список сотрудников");
            service.addEmployee(new Developer("Иванов", 80000, 2019, Position.MIDDLE, "Java"));
            service.addEmployee(new Developer("Петров", 60000, 2021, Position.JUNIOR, "Python"));
            service.addEmployee(new Manager("Сидорова", 100000, 2015, Position.SENIOR, 5));
            service.addEmployee(new Manager("Козлов", 120000, 2010, Position.LEAD, 12));
        } else {
            try {
                for (Employee e : loaded) {
                    service.addEmployee(e);
                }
            } catch (InvalidSalaryException ex) {
                System.err.println("Ошибка в employees.json — " + ex.getMessage());
                System.err.println("Файл оставлен без изменений.");
                return;
            }
            System.out.println("загрузили " + loaded.size() + " сотрудников из файла");
        }

        service.printReport();
        System.out.println("всего бонусов: " + service.totalBonus());

        // сохраняем список в json
        try {
            storage.save(service.getStaff());
            System.out.println("сохранено в employees.json");
        } catch (IOException e) {
            System.err.println("ошибка при сохранении: " + e.getMessage());
        }

        // демонстрация стандартного исключения
        System.out.println("\n-- тест IndexOutOfBoundsException --");
        try {
            Employee e = service.getByIndex(10);
            System.out.println(e);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("ошибка: " + ex.getMessage());
        }

        // демонстрация проверяемого исключения
        System.out.println("\n-- тест EmployeeNotFoundException --");
        try {
            Employee found = service.findByFio("Несуществующий");
            System.out.println("найден: " + found);
        } catch (EmployeeNotFoundException ex) {
            System.out.println("ошибка: " + ex.getMessage());
        }

        // демонстрация непроверяемого исключения
        System.out.println("\n-- тест InvalidSalaryException --");
        try {
            service.addEmployee(new Developer("Тестовый", 10000, 2024, Position.JUNIOR, "C++"));
        } catch (InvalidSalaryException ex) {
            System.out.println("ошибка: " + ex.getMessage());
        }
    }
}