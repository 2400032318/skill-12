package com.klu.backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.backend.entity.Student;
import com.klu.backend.repository.studentRepository;

@Service
public class studentService {

    @Autowired
    private studentRepository repo;

    public Student saveStudent(Student student){
        return repo.save(student);
    }

    public List<Student> getAllStudents(){
        return repo.findAll();
    }

    public Student updateStudent(Long id, Student student){
        Student s = repo.findById(id).get();
        s.setName(student.getName());
        s.setEmail(student.getEmail());
        s.setCourse(student.getCourse());
        return repo.save(s);
    }

    public void deleteStudent(Long id){
        repo.deleteById(id);
    }
}
