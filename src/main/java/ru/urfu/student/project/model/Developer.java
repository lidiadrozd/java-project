package ru.urfu.student.project.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,
        getterVisibility = JsonAutoDetect.Visibility.NONE)
public class Developer extends Employee {
    private String language;

    protected Developer() {  // для Jackson
    }

    public Developer(String fio, double salary, int year, Position position, String language) {
        super(fio, salary, year, position);
        this.language = language;
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.15 + allowance();
    }

    @Override
    public String getInfo() {
        return "Разработчик " + getFio() + " (" + language + ", " + getPosition() + "), бонус " + calculateBonus();
    }
}