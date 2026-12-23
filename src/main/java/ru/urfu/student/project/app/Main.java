package ru.urfu.student.project.app;

import ru.urfu.student.project.model.*;
import ru.urfu.student.project.service.EmployeeService;
import ru.urfu.student.project.service.JsonStorage;

import java.io.IOException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        CompanySettings settings = new CompanySettings("УрФУ-Софт", 30, "Екатеринбург");
        EmployeeService service = new EmployeeService(settings);
        JsonStorage storage = new JsonStorage("employees.json");

        // грузим сотрудников из файла
        ArrayList<Employee> loaded = storage.load();
        if (loaded.isEmpty()) {
            System.out.println("файл пустой, создаём список сотрудников");
            service.addEmployee(new Developer("Иванов", 80000, 2019, Position.MIDDLE, "Java"));
            service.addEmployee(new Developer("Петров", 60000, 2021, Position.JUNIOR, "Python"));
            service.addEmployee(new Manager("Сидорова", 100000, 2015, Position.SENIOR, 5));
            service.addEmployee(new Manager("Козлов", 120000, 2010, Position.LEAD, 12));
        } else {
            System.out.println("загрузили " + loaded.size() + " сотрудников из файла");
            for (Employee e : loaded) {
                service.addEmployee(e);
            }
        }

        service.printReport();
        System.out.println("всего бонусов: " + service.totalBonus());

        // сохраняем список в json
        try {
            storage.save(service.getStaff());
            System.out.println("сохранено в employees.json");
        } catch (IOException e) {
            System.out.println("ошибка при сохранении: " + e.getMessage());
        }
    }
}