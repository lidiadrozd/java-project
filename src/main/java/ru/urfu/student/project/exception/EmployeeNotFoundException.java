package ru.urfu.student.project.exception;

// проверяемое исключение - наследуется от Exception
// используется когда сотрудник не найден по ФИО
public class EmployeeNotFoundException extends Exception {

    public EmployeeNotFoundException(String message) {
        super(message);
    }

    public EmployeeNotFoundException(String fio, String reason) {
        super("Сотрудник '" + fio + "' не найден: " + reason);
    }
}