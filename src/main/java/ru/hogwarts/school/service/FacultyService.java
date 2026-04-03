package ru.hogwarts.school.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import ru.hogwarts.school.model.Faculty;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class FacultyService {
    private HashMap<Long, Faculty> faculties = new HashMap<>();
    private Long facultyId = 0L;

    public Faculty createFaculty(Faculty faculty) {
       faculty.setId(++facultyId);
        faculties.put(facultyId, faculty);
        return faculty;
    }

    public ResponseEntity<Faculty> getFacultyById(Long id) {

        Faculty faculty = faculties.get(id);
        if (faculty == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(faculty);
    }

    public ResponseEntity<Faculty> updateFaculty(Faculty faculty) {
       Faculty foundFaculty = faculties.put(faculty.getId(), faculty);
        if (foundFaculty == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(faculty);
    }

    public Faculty deleteFaculty(Long id) {

       return faculties.remove(id);
    }


    public Collection<Faculty> getFacultyByColor(String color) {
        return faculties.values().stream()
                .filter(s -> s.getColor().equals(color))
                .collect(Collectors.toList());
    }
}
