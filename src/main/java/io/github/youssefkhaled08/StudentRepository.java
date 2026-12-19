package io.github.youssefkhaled08;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class StudentRepository {
    private HashMap<Integer, Student> students = new HashMap<>();

    public void addStudent(Student student) {
        students.put(student.getId(), student);
    }

    public Student getStudentById(int id) throws StudentNotFoundException {
        Student student = students.get(id);
        if (student != null) {
            return student;
        } else {
            throw new StudentNotFoundException(id);
        }
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students.values());
    }

    public List<Student> getHonorsStudents() {
        return students.values().stream()
                .filter(student -> student.getGpa() >= 3.5)
                .collect(Collectors.toList());
    }

    public void deleteStudent(int id) throws StudentNotFoundException {
        Student student = students.remove(id);
        if (student == null) {
            throw new StudentNotFoundException(id);
        }
    }
}
