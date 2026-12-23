package ru.urfu.student.project.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = Developer.class, name = "developer"),
        @JsonSubTypes.Type(value = Manager.class, name = "manager")
})
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,
        getterVisibility = JsonAutoDetect.Visibility.NONE)
public abstract class Employee implements Comparable<Employee> {
    private static final int CURRENT_YEAR = 2026;

    private String fio;
    private double salary;
    private int yearEmployed;
    private Position position;

    protected Employee() {
    }

    public Employee(String fio, double salary, int yearEmployed, Position position) {
        if (salary < 0)
            throw new IllegalArgumentException("з/п не может быть < 0");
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
        return CURRENT_YEAR - yearEmployed;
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