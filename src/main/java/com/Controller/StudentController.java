package com.Controller;

import java.util.List;

import com.Entity.Student;
import com.Services.StudentService;

public class StudentController {

    StudentService service = new StudentService();

    public void saveStudent(Student student) {
        service.saveStudent(student);
    }

    public Student getStudentById(int id) {
        return service.getStudentById(id);
    }

    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    public void updateStudent(Student student) {
        service.updateStudent(student);
    }

    public void deleteStudent(int id) {
        service.deleteStudent(id);
    }

    public List<Student> searchByName(String name) {
        return service.searchByName(name);
    }

    public Long countStudents() {
        return service.countStudents();
    }
}