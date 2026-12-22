package ru.urfu.student.project.model;

public class Manager extends Employee {
    private int teamSize;

    public Manager(String fio, double salary, int year, Position position, int teamSize) {
        super(fio, salary, year, position);
        this.teamSize = teamSize;
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.25 + allowance() + teamSize * 1000;
    }

    @Override
    public String getInfo() {
        return "Менеджер " + getFio() + " (" + getPosition() + ", команда " + teamSize + "), бонус " + calculateBonus();
    }
}