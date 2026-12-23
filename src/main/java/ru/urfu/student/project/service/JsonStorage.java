package ru.urfu.student.project.service;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import ru.urfu.student.project.model.Employee;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;

public class JsonStorage {
    private final ObjectMapper mapper;
    private final Path file;
    private final JavaType listType;
    private boolean loadFailed;

    public JsonStorage(String path) {
        file = Path.of(path).toAbsolutePath();
        mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
        mapper.enable(DeserializationFeature.FAIL_ON_TRAILING_TOKENS);
        listType = mapper.getTypeFactory()
                .constructCollectionType(ArrayList.class, Employee.class);
    }

    public boolean hasLoadFailed() {
        return loadFailed;
    }

    public ArrayList<Employee> load() {
        loadFailed = false;
        try {
            if (Files.notExists(file) || Files.size(file) == 0) {
                return new ArrayList<>();
            }

            ArrayList<Employee> staff = mapper.readValue(file.toFile(), listType);
            if (staff == null) {
                throw new IOException("Ожидался массив сотрудников");
            }

            for (Employee e : staff) {
                if (e == null || e.getPosition() == null
                        || e.getFio() == null || e.getFio().isBlank()) {
                    throw new IOException("Проверьте ФИО и должность каждого сотрудника");
                }
            }
            return staff;
        } catch (IOException ex) {
            loadFailed = true;
            System.err.println("Ошибка чтения " + file.getFileName() + " — " + ex.getMessage());
            return new ArrayList<>();
        }
    }

    public void save(ArrayList<Employee> staff) throws IOException {
        if (loadFailed) {
            throw new IOException("Сохранение отменено из-за ошибки чтения");
        }

        // Заменяем исходный файл только после успешной записи всего списка.
        Path temp = Files.createTempFile(file.getParent(), "employees-", ".tmp");
        try {
            mapper.writerFor(listType).writeValue(temp.toFile(), staff);
            Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temp);
        }
    }
}