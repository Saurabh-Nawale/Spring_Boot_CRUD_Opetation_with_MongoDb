package org.example.student.Repository;

import org.example.student.model.Student;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


public interface StudentRepository extends MongoRepository<Student, String> {
}