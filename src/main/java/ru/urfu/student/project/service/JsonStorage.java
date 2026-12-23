package ru.urfu.student.project.service;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import ru.urfu.student.project.model.Employee;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class JsonStorage {
    private final ObjectMapper mapper;
    private final File file;
    private final JavaType listType;

    public JsonStorage(String path) {
        this.mapper = new ObjectMapper();
        this.mapper.enable(SerializationFeature.INDENT_OUTPUT);
        this.file = new File(path);
        this.listType = mapper.getTypeFactory()
                .constructCollectionType(ArrayList.class, Employee.class);
    }

    public ArrayList<Employee> load() {
        ArrayList<Employee> result = new ArrayList<>();
        if (!file.exists()) {
            return result;
        }
        try {
            result = mapper.readValue(file, listType);
        } catch (IOException e) {
            System.out.println("файл повреждён или в старом формате, начинаем с чистого");
        }
        return result;
    }

    public void save(ArrayList<Employee> staff) throws IOException {
        mapper.writerFor(listType).writeValue(file, staff);
    }
}