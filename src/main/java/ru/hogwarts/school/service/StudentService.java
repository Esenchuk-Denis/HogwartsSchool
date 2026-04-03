package ru.hogwarts.school.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import ru.hogwarts.school.model.Student;

import java.util.Collection;
import java.util.HashMap;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private HashMap<Long, Student> students = new HashMap<>();
    private Long studId = 0L;

    public Student createStudent(@RequestBody Student student) {
        student.setId(++studId);
        students.put(studId, student);
        return student;
    }

    public ResponseEntity <Student> getStudent(Long id) {
        Student student = students.get(id);
        if (student == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(student);
    }

    public ResponseEntity<Student> updateStudent(@RequestBody Student student) {
        Student foundStudent = students.put(student.getId(), student);
        if (foundStudent == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(foundStudent);
    }

    public Student deleteStudent(Long id) {
        return students.remove(id);
    }

    public Collection<Student> getStudentByAge(int age) {
        return students.values().stream().filter(s->s.getAge() == age).collect(Collectors.toList());

    }

}
