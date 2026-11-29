tService(ProgrammeService programmeService)
    {
        this.programmeService = programmeService;
    }

    /**
     * Adds a student to the system.
     *
     * @param student the student to add
     * @throws IllegalArgumentException if the student is null, the ID is
     *         already used, or the student's programme does not exist
     */
    public void addStudent(Student student)
    {
        if (student == null)
        {
            throw new IllegalArgumentException("Student must not be null.");
        }
        if (findById(student.getId()) != null)
        {
            throw new IllegalArgumentException(
                    "Duplicate student ID: " + student.getId());
        }
        Programme p = student.getProgramme();
        if (p != null && programmeService.findByCode(p.getCode()) == null)
        {
            throw new IllegalArgumentException(
                    "Unknown programme: " + p.getCode());
        }

        students.add(student);

        /*
         * TEAM INTEGRATION POINTpackage service;

import java.util.ArrayList;
import java.util.List;

import model.Programme;
import model.Student;

/**
 * Manages students in the records system, including validation and
 * registration on programmes.
 */
public class StudentService
{
    private final List<Student> students = new ArrayList<>();
    private final ProgrammeService programmeService;

    /**
     * Creates a student service.
     *
     * @param programmeService the service used to check that programmes exist
     */
    public Studen
         *
         * Save student to CSV repository
         * when CSV functionality is completed.
         */
    }

    /**
     * Registers an existing student on an existing programme.
     *
     * @param studentId the ID of the student
     * @param programmeCode the code of the programme
     * @throws IllegalArgumentException if the student or programme does not
     *         exist, or the student is already registered
     */
    public void registerStudent(String studentId, String programmeCode)
    {
        Student student = findById(studentId);
        if (student == null)
        {
            throw new IllegalArgumentException("Unknown student: " + studentId);
        }
        Programme programme = programmeService.findByCode(programmeCode);
        if (programme == null)
        {
            throw new IllegalArgumentException(
                    "Unknown programme: " + programmeCode);
        }
        student.registerOn(programme);
    }

    /**
     * Finds a student by ID.
     *
     * @param id the student ID
     * @return the matching student, or {@code null} if none exists
     */
    public Student findById(String id)
    {
        for (Student s : students)
        {
            if (s.getId().equals(id))
            {
                return s;
            }
        }
        return null;
    }

    /**
     * Returns all students.
     *
     * @return the list of students
     */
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
