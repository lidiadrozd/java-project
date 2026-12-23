package ru.urfu.student.project.service;

import ru.urfu.student.project.model.*;
import ru.urfu.student.project.exception.*;
import java.util.ArrayList;
import java.util.Collections;

public class EmployeeService {

    private final CompanySettings settings;
    private final ArrayList<Employee> staff;

    // константы - диапазон допустимых зарплат
    private static final double MIN_SALARY = 30000;
    private static final double MAX_SALARY = 500000;

    public EmployeeService(CompanySettings settings) {
        this.settings = settings;
        this.staff = new ArrayList<>();
    }

    // метод с непроверяемым исключением
    public void addEmployee(Employee e) {
        double salary = e.getSalary();
        if (!Double.isFinite(salary) || salary < MIN_SALARY || salary > MAX_SALARY) {
            throw new InvalidSalaryException(salary, MIN_SALARY, MAX_SALARY);
        }
        staff.add(e);
    }

    // метод с проверяемым исключением
    public Employee findByFio(String fio) throws EmployeeNotFoundException {
        for (Employee e : staff) {
            if (e.getFio().equalsIgnoreCase(fio)) {
                return e;
            }
        }
        throw new EmployeeNotFoundException(fio, "нет такого сотрудника в списке");
    }

    // метод со стандартным исключением IndexOutOfBoundsException
    public Employee getByIndex(int index) {
        return staff.get(index);  // если index >= size - бросит само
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
        System.out.println("=== Отчёт компании " + settings.companyName() +
                " (" + settings.city() + ") ===");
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

    public int getStaffCount() {
        return staff.size();
    }

    public ArrayList<Employee> getStaff() {
        return new ArrayList<>(staff);
    }
}