package com.fe.service;

import java.util.List;
import com.fe.pojo.Student;
import com.fe.dao.repository.IStudentRepository;
import com.fe.dao.repository.StudentRepository;

public class StudentService implements IStudentService {
    private final IStudentRepository iStudentRepo;

    public StudentService(String fileName) {
        this.iStudentRepo = new StudentRepository(fileName);
    }

    @Override public void save(Student student) { iStudentRepo.save(student); }
    @Override public List<Student> findAll() { return iStudentRepo.findAll(); }
    @Override public void delete(int studentID) { iStudentRepo.delete(studentID); }           // int ✅
    @Override public Student findById(int studentID) { return iStudentRepo.findById(studentID); } // int ✅
    @Override public void update(Student student) { iStudentRepo.update(student); }
}
