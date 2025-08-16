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

    //create student
    public Student save(Student student) {
        return repo.save(student);
    }


    // Fetch all students
    public List<Student> getAll() {
        return repo.findAll();
    }

    // Get a student by ID

    public Student getById(String id) {
        return repo.findById(id).orElse(null);
    }
//    // update a student by ID
    public Student update(String id, Student student) {
        Student old = repo.findById(id).orElse(null);
        if (old != null) {
            old.setName(student.getName());
            old.setEmail(student.getEmail());
            return repo.save(old);
        }
        return null;
    }

    // Delete a student by ID

    public void delete(String id) {
        repo.deleteById(id);
    }
}
