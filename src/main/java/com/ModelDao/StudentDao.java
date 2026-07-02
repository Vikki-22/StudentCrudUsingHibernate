package com.ModelDao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.Entity.Student;
import com.Util.HibernateUtil;

public class StudentDao {

    // ================= INSERT =================

    public void saveStudent(Student student) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.persist(student);

        tx.commit();
        session.close();

        System.out.println("Student Saved Successfully...");
    }

    // ================= VIEW BY ID =================

    public Student getStudentById(int id) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Student student = session.get(Student.class, id);

        session.close();

        return student;
    }

    // ================= VIEW ALL =================

    public List<Student> getAllStudents() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Student> list = session
                .createQuery("from Student", Student.class)
                .list();

        session.close();

        return list;
    }

    // ================= UPDATE =================

    public void updateStudent(Student student) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        session.merge(student);

        tx.commit();

        session.close();

        System.out.println("Student Updated Successfully...");
    }

    // ================= DELETE =================

    public void deleteStudent(int id) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        Student student = session.get(Student.class, id);

        if (student != null) {

            session.remove(student);

            System.out.println("Student Deleted Successfully...");
        } else {

            System.out.println("Student Not Found...");
        }

        tx.commit();

        session.close();

    }

    // ================= SEARCH BY NAME =================

    public List<Student> searchByName(String name) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Student> list = session
                .createQuery("from Student where name=:n", Student.class)
                .setParameter("n", name)
                .list();

        session.close();

        return list;
    }

    // ================= COUNT =================

    public Long countStudents() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Long total = session
                .createQuery("select count(s) from Student s", Long.class)
                .uniqueResult();

        session.close();

        return total;
    }

}