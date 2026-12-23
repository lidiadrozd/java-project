package ru.urfu.student.project.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import java.time.Year;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = Developer.class, name = "developer"),
        @JsonSubTypes.Type(value = Manager.class, name = "manager")
})
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,
        getterVisibility = JsonAutoDetect.Visibility.NONE)
public abstract class Employee implements Comparable<Employee> {

    private String fio;
    private double salary;
    private int yearEmployed;
    private Position position;

    protected Employee() {
    }

    public Employee(String fio, double salary, int yearEmployed, Position position) {
        if (!Double.isFinite(salary) || salary < 0) {
            throw new IllegalArgumentException("Зарплата должна быть конечным числом не меньше нуля");
        }
        this.fio = fio;
        this.salary = salary;
        this.yearEmployed = yearEmployed;
        this.position = position;
    }

    public double getSalary() { return salary; }
    public String getFio() { return fio; }
    public int getYear() { return yearEmployed; }
    public Position getPosition() { return position; }

    public int experience() {
        return Year.now().getValue() - yearEmployed;
    }

    public abstract double calculateBonus();

    public double allowance() {
        return position.getAllowance();
    }

    public String getInfo() {
        return fio + ", " + position + ", з/п " + salary;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{" + fio + ", " + position + "}";
    }

    @Override
    public int compareTo(Employee other) {
        return Double.compare(this.salary, other.salary);
    }
}