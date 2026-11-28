package service;

import java.util.ArrayList;
import java.util.List;

import model.Student;

public class StudentService
{
    private List<Student> students;

    public StudentService()
    {
        students = new ArrayList<>();
    }

    public void addStudent(Student student)
    {
        /*
         * TEAM INTEGRATION POINT
         *
         * Add validation:
         *
         * - Unique student ID
         * - Programme exists
         * - Correct registration
         */

        students.add(student);

        /*
         * TEAM INTEGRATION POINT
         *
         * Save student to CSV repository
         * when CSV functionality is completed.
         */
    }

    public List<Student> getStudents()
    {
        /*
         * TEAM INTEGRATION POINT
         *
         * Eventually return data from repository.
         */

        return students;
    }
}