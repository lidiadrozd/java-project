package ru.urfu.student.project.app;

import ru.urfu.student.project.model.*;
import ru.urfu.student.project.service.EmployeeService;

public class Main {
    public static void main(String[] args) {

        CompanySettings settings = new CompanySettings("УрФУ-Софт", 30, "Екатеринбург");
        EmployeeService service = new EmployeeService(settings);

        service.addEmployee(new Developer("Иванов", 80000, 2019, Position.MIDDLE, "Java"));
        service.addEmployee(new Developer("Петров", 60000, 2021, Position.JUNIOR, "Python"));
        service.addEmployee(new Manager("Сидорова", 100000, 2015, Position.SENIOR, 5));
        service.addEmployee(new Manager("Козлов", 120000, 2010, Position.LEAD, 12));

        service.printReport();
        System.out.println("\nобщий фонд бонусов: " + service.totalBonus());

        CompanySettings s1 = new CompanySettings("Бета", 20, "Москва");
        CompanySettings s2 = new CompanySettings("Альфа", 25, "СПб");
        System.out.println("\nсравнение record: " + s1.compareTo(s2));
    }
}