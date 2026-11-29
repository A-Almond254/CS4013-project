package service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import model.Programme;
import model.Student;

/**
 * Loads and saves programmes and students as CSV files.
 * The first line of each file is a header and is skipped on loading.
 */
public class CsvRepository
{
    private final Path programmesFile;
    private final Path studentsFile;

    /**
     * Creates a repository that reads and writes in the given folder.
     *
     * @param folder the folder holding programmes.csv and students.csv
     */
    public CsvRepository(String folder)
    {
        this.programmesFile = Paths.get(folder, "programmes.csv");
        this.studentsFile = Paths.get(folder, "students.csv");
    }

    /**
     * Loads programmes into the given service.
     *
     * @param programmeService the service to fill
     * @throws IOException if the file cannot be read
     */
    public void loadProgrammes(ProgrammeService programmeService) throws IOException
    {
        List<String> lines = Files.readAllLines(programmesFile);
        for (int i = 1; i < lines.size(); i++)
        {
            if (lines.get(i).trim().isEmpty())
            {
                continue;
            }
            String[] parts = lines.get(i).split(",", -1);
            programmeService.addProgramme(
                    new Programme(parts[0].trim(), parts[1].trim()));
        }
    }

    /**
     * Loads students into the given service. Programmes must be loaded first.
     *
     * @param studentService the service to fill
     * @param programmeService used to look up each student's programme
     * @throws IOException if the file cannot be read
     */
    public void loadStudents(StudentService studentService,
                             ProgrammeService programmeService) throws IOException
    {
        List<String> lines = Files.readAllLines(studentsFile);
        for (int i = 1; i < lines.size(); i++)
        {
            if (lines.get(i).trim().isEmpty())
            {
                continue;
            }
            String[] parts = lines.get(i).split(",", -1);
            Programme programme = null;
            if (parts.length > 2 && !parts[2].trim().isEmpty())
            {
                programme = programmeService.findByCode(parts[2].trim());
            }
            studentService.addStudent(
                    new Student(parts[0].trim(), parts[1].trim(), programme));
        }
    }

    /**
     * Saves all programmes.
     *
     * @param programmeService the service holding the programmes
     * @throws IOException if the file cannot be written
     */
    public void saveProgrammes(ProgrammeService programmeService) throws IOException
    {
        List<String> lines = new ArrayList<>();
        lines.add("code,programmeName");
        for (Programme p : programmeService.getProgrammes())
        {
            lines.add(p.getCode() + "," + p.getProgrammeName());
        }
        Files.write(programmesFile, lines);
    }

    /**
     * Saves all students.
     *
     * @param studentService the service holding the students
     * @throws IOException if the file cannot be written
     */
    public void saveStudents(StudentService studentService) throws IOException
    {
        List<String> lines = new ArrayList<>();
        lines.add("id,name,programmeCode");
        for (Student s : studentService.getStudents())
        {
            String code = s.getProgramme() == null ? "" : s.getProgramme().getCode();
            lines.add(s.getId() + "," + s.getName() + "," + code);
        }
        Files.write(studentsFile, lines);
    }
}
