package com.fe.dao;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import com.example.pojo.Student;



public class StudentDAO {

    private static EntityManager em;
    private static EntityManagerFactory emf;

    public void save(Student student) {
    EntityManager em = null;
    try {
        // Tạo EntityManager từ factory
        em = emf.createEntityManager();

        // Bắt đầu transaction
        em.getTransaction().begin();

        // Lưu đối tượng Student vào DB
        em.persist(student);

        // Commit transaction
        em.getTransaction().commit();

        System.out.println("Student saved successfully: " + student);
    } catch (Exception e) {
        // Nếu có lỗi thì rollback lại transaction
        if (em != null && em.getTransaction().isActive()) {
            em.getTransaction().rollback();
        }
        System.err.println("Error saving student: " + e.getMessage());
    } finally {
        // Đảm bảo EntityManager được đóng
        if (em != null && em.isOpen()) {
            em.close();
        }
    }
}

    

    public StudentDAO(String persistanceName) {
        emf = Persistence.createEntityManagerFactory(persistanceName);
    }

    

     public List<Student> getStudents() {
        List<Student> students = null;
        try {
            em = emf.createEntityManager();
            em.getTransaction().begin();
            students = em.createQuery("from Student").getResultList();
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        } finally {
            em.close();
        }
        return students;
    }

     public void delete(int studentID) {
        try {
            em = emf.createEntityManager();
            em.getTransaction().begin();
            Student s = em.find(Student.class, studentID);
            em.remove(s);
            em.getTransaction().commit();
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        } finally {
            em.close();
        }
    }

     public Student findById(int studentID) {
        Student student = null;
        try {
            em = emf.createEntityManager();
            em.getTransaction().begin();
            student = em.find(Student.class, studentID);
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        } finally {
            em.close();
        }
        return student;
    }

     public void update(Student student) {
        try {
            em = emf.createEntityManager();
            em.getTransaction().begin();
            Student s = em.find(Student.class, student.getId());
            if (s != null) {
                s.setFirstName(student.getFirstName());
                s.setLastName(student.getLastName());
                s.setMarks(student.getMarks());
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        } finally {
            em.close();
        }
    }
}
