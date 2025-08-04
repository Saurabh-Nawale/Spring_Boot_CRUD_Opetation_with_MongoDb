package org.example.student.services;




import org.example.student.model.Student;
import org.example.student.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServices {

    @Autowired
    private StudentRepository repo;

    public Student save(Student student) {
        return repo.save(student);
    }

    public List<Student> getAll() {
        return repo.findAll();
    }

    public Student getById(String id) {
        return repo.findById(id).orElse(null);
    }

    public Student update(String id, Student student) {
        Student old = repo.findById(id).orElse(null);
        if (old != null) {
            old.setName(student.getName());
            old.setEmail(student.getEmail());
            return repo.save(old);
        }
        return null;
    }

    public void delete(String id) {
        repo.deleteById(id);
    }
}
