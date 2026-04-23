package service;

import dao.StudentDAO;
import model.Student;
import java.util.*;

public class StudentService {

    StudentDAO dao = new StudentDAO();

    public void showAllStudents() {

        List<Student> list = dao.getAllStudents();

        for (Student s : list) {
            System.out.println(
                    s.getId() + " " +
                            s.getName() + " " +
                            s.getEmail() + " " +
                            s.getCourse() + " " +
                            s.getMarks()
            );
        }
    }
    public void addStudent(Student s) {
        dao.addStudent(s);
        System.out.println("✅ Student Added Successfully!");
    }
    public void deleteStudent(int id) {
        dao.deleteStudent(id);
        System.out.println("🗑 Student Deleted!");
    }
    public void updateStudent(int id, String name, String email, String course, int marks) {
        dao.updateStudent(id, name, email, course, marks);
    }
}