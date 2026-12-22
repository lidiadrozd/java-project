package ru.urfu.student.project.model;

public enum Position {
    JUNIOR(1),       // новичок
    MIDDLE(2),       // средний
    SENIOR(3),       // опытный
    LEAD(4);         // ведущий

    private final int level;  // грейд должности

    // конструктор enum - вызывается автоматически для каждого значения
    Position(int level) {
        this.level = level;
    }

    public int getLevel() { return level; }

    // метод для switch - надбавка зависит от грейда
    public double getAllowance() {
        return switch (this) {
            case JUNIOR -> 5000;
            case MIDDLE -> 15000;
            case SENIOR -> 30000;
            case LEAD -> 50000;
        };
    }
}