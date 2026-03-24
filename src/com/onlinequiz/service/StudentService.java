package com.onlinequiz.service;

import com.onlinequiz.model.Student;
import com.onlinequiz.storage.DataStore;

public class StudentService {
    private final DataStore store = DataStore.getInstance();

    public Student register(String username, String password, String displayName) {
        boolean exists = store.getStudents().stream()
                .anyMatch(s -> s.getUsername().equalsIgnoreCase(username));
        if (exists) return null;

        Student student = new Student(username, password, displayName);
        store.addStudent(student);
        return student;
    }

    public Student login(String username, String password) {
        return store.getStudents().stream()
                .filter(s -> s.getUsername().equalsIgnoreCase(username) && s.getPassword().equals(password))
                .findFirst()
                .orElse(null);
    }

    public Student getStudentById(String id) {
        return store.getStudents().stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
