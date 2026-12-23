package ru.urfu.student.project.exception;

// непроверяемое исключение - наследуется от RuntimeException
// нарушение бизнес-правила: з/п вне диапазона
public class InvalidSalaryException extends RuntimeException {

    private final double salary;
    private final double minSalary;
    private final double maxSalary;

    public InvalidSalaryException(double salary, double minSalary, double maxSalary) {
        super("Недопустимая зарплата " + salary +
                ". Допустимый диапазон: " + minSalary + " - " + maxSalary);
        this.salary = salary;
        this.minSalary = minSalary;
        this.maxSalary = maxSalary;
    }

    public double getSalary() { return salary; }
    public double getMinSalary() { return minSalary; }
    public double getMaxSalary() { return maxSalary; }
}