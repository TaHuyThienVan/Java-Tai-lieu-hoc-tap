package com.fe.main;

import java.util.Scanner;
import com.fe.dao.StudentDAO;
import com.fe.pojo.Student;

public class StudentMain {

    public static void main(String[] args) {

        System.out.println("+++++++++MENU+++++++++");
        System.out.println("1. Add Student");
        System.out.println("2. Delete Student");
        System.out.println("3. Update Student");
        System.out.println("4. Get a Student");
        System.out.println("0. QUIT");
        System.out.println("+++++++++END+++++++++");

        int inputKey = -1;

        while (inputKey != 0) {
            Scanner console = new Scanner(System.in);
            System.out.println("Please enter a number !");
            inputKey = console.nextInt();

            StudentDAO studentDAO = new StudentDAO("JPAs");
            Student student = new Student("Lam", "Nguyen", 9);

            switch (inputKey) {
                case 0:
                    break;

                case 1:
                    studentDAO.save(student);
                    break;

                case 2:
                    studentDAO.delete(1);
                    break;

                case 3:
                    student = new Student(1, "Sang", "Nguyen", 9);
                    studentDAO.update(student);
                    break;

                case 4:
                    studentDAO.findById(1);
                    break;

                default:
                    System.out.println("Please choose menu !");
            }
        }
    }
}
