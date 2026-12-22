package ru.urfu.student.project.service;

import ru.urfu.student.project.model.*;
import java.util.ArrayList;
import java.util.Collections;

public class EmployeeService {

    private final CompanySettings settings;
    private final ArrayList<Employee> staff;

    public EmployeeService(CompanySettings settings) {
        this.settings = settings;
        this.staff = new ArrayList<>();
    }

    public void addEmployee(Employee e) {
        staff.add(e);
    }

    public String describePosition(Employee e) {
        return switch (e.getPosition()) {
            case JUNIOR -> e.getFio() + " - новичок, требует наставника";
            case MIDDLE -> e.getFio() + " - самостоятельный сотрудник";
            case SENIOR -> e.getFio() + " - может вести задачи";
            case LEAD -> e.getFio() + " - лидер команды";
        };
    }

    public void printReport() {
        System.out.println("=== Отчёт компании " + settings.companyName() + " (" + settings.city() + ") ===");
        System.out.println("макс. процент бонуса: " + settings.maxBonusPercent() + "%\n");

        for (Employee e : staff) {
            System.out.println(e.getInfo());
            System.out.println("  " + describePosition(e));
        }

        Collections.sort(staff);
        System.out.println("\n-- после сортировки по з/п --");
        for (Employee e : staff) System.out.println(e);
    }

    public double totalBonus() {
        double sum = 0;
        for (Employee e : staff) sum += e.calculateBonus();
        return sum;
    }
}