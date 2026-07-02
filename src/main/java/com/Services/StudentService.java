package com.Services;

import java.util.List;

import com.Entity.Student;
import com.ModelDao.StudentDao;

public class StudentService {

    StudentDao dao = new StudentDao();

    public void saveStudent(Student student) {
        dao.saveStudent(student);
    }

    public Student getStudentById(int id) {
        return dao.getStudentById(id);
    }

    public List<Student> getAllStudents() {
        return dao.getAllStudents();
    }

    public void updateStudent(Student student) {
        dao.updateStudent(student);
    }

    public void deleteStudent(int id) {
        dao.deleteStudent(id);
    }

    public List<Student> searchByName(String name) {
        return dao.searchByName(name);
    }

    public Long countStudents() {
        return dao.countStudents();
    }
}