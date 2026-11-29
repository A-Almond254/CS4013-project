package test;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.file.Path;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import model.Programme;
import model.Student;
import service.CsvRepository;
import service.ProgrammeService;
import service.StudentService;

/**
 * Tests for the students and programmes section.
 */
public class StudentServiceTest
{
    private ProgrammeService programmes;
    private StudentService students;

    @BeforeEach
    void setUp()
    {
        programmes = new ProgrammeService();
        students = new StudentService(programmes);
        programmes.addProgramme(new Programme("LM118", "Computer Systems"));
    }

    @Test
    void addStudentStoresStudent()
    {
        students.addStudent(new Student("00123456", "Alex Ryan", null));
        assertNotNull(students.findById("00123456"));
        assertEquals(1, students.getStudents().size());
    }

    @Test
    void duplicateStudentIdIsRejected()
    {
        students.addStudent(new Student("00123456", "Alex Ryan", null));
        assertThrows(IllegalArgumentException.class, () ->
                students.addStudent(new Student("00123456", "Other", null)));
    }

    @Test
    void studentWithUnknownProgrammeIsRejected()
    {
        Programme unknown = new Programme("XX999", "Unknown");
        assertThrows(IllegalArgumentException.class, () ->
                students.addStudent(new Student("00123456", "Alex Ryan", unknown)));
    }

    @Test
    void registerStudentSetsProgramme()
    {
        students.addStudent(new Student("00123456", "Alex Ryan", null));
        students.registerStudent("00123456", "LM118");
        assertEquals("LM118", students.findById("00123456").getProgramme().getCode());
    }

    @Test
    void registeringTwiceIsRejected()
    {
        students.addStudent(new Student("00123456", "Alex Ryan", null));
        students.registerStudent("00123456", "LM118");
        assertThrows(IllegalArgumentException.class, () ->
                students.registerStudent("00123456", "LM118"));
    }

    @Test
    void registeringUnknownStudentIsRejected()
    {
        assertThrows(IllegalArgumentException.class, () ->
                students.registerStudent("99999999", "LM118"));
    }

    @Test
    void findByIdReturnsNullWhenMissing()
    {
        assertNull(students.findById("00000000"));
    }

    @Test
    void duplicateProgrammeCodeIsRejected()
    {
        assertThrows(IllegalArgumentException.class, () ->
                programmes.addProgramme(new Programme("LM118", "Copy")));
    }

    @Test
    void blankProgrammeCodeIsRejected()
    {
        assertThrows(IllegalArgumentException.class, () ->
                new Programme(" ", "Name"));
    }

    @Test
    void csvSaveThenLoadKeepsData(@TempDir Path folder) throws IOException
    {
        students.addStudent(new Student("00123456", "Alex Ryan", null));
        students.registerStudent("00123456", "LM118");

        CsvRepository repo = new CsvRepository(folder.toString());
        repo.saveProgrammes(programmes);
        repo.saveStudents(students);

        ProgrammeService loadedProgrammes = new ProgrammeService();
        StudentService loadedStudents = new StudentService(loadedProgrammes);
        repo.loadProgrammes(loadedProgrammes);
        repo.loadStudents(loadedStudents, loadedProgrammes);

        Student loaded = loadedStudents.findById("00123456");
        assertNotNull(loaded);
        assertEquals("Alex Ryan", loaded.getName());
        assertEquals("LM118", loaded.getProgramme().getCode());
    }
}
