package com.fe.service;

import java.util.List;
import com.fe.pojo.Student;

public interface IStudentService {
    List<Student> findAll();
    void save(Student student);
    void delete(int studentID);        // int ✅
    Student findById(int studentID);   // int ✅
    void update(Student student);
}
