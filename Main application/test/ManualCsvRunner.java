package test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

import model.Programme;
import model.Student;
import service.CsvRepository;
import service.ProgrammeService;
import service.StudentService;

public class ManualCsvRunner
{
    public static void main(String[] args) throws IOException
    {
        String folder = "manualdata";
        Files.createDirectories(Paths.get(folder));

        ProgrammeService programmes = new ProgrammeService();
        StudentService students = new StudentService(programmes);
        CsvRepository repo = new CsvRepository(folder);

        if (Files.exists(Paths.get(folder, "programmes.csv"))
                && Files.exists(Paths.get(folder, "students.csv")))
        {
            repo.loadProgrammes(programmes);
            repo.loadStudents(students, programmes);
            System.out.println("Loaded existing data from " + folder);
        }

        Scanner in = new Scanner(System.in);
        boolean running = true;
        while (running)
        {
            System.out.println();
            System.out.println("1 Add programme");
            System.out.println("2 Add student");
            System.out.println("3 Register student on programme");
            System.out.println("4 List everything");
            System.out.println("0 Save and exit");
            System.out.print("Choice: ");
            String choice = in.nextLine().trim();

            try
            {
                switch (choice)
                {
                    case "1":
                        System.out.print("Programme code: ");
                        String code = in.nextLine();
                        System.out.print("Programme name: ");
                        String pname = in.nextLine();
                        programmes.addProgramme(new Programme(code, pname));
                        break;
                    case "2":
                        System.out.print("Student ID: ");
                        String id = in.nextLine();
                        System.out.print("Student name: ");
                        String sname = in.nextLine();
                        students.addStudent(new Student(id, sname, null));
                        break;
                    case "3":
                        System.out.print("Student ID: ");
                        String sid = in.nextLine();
                        System.out.print("Programme code: ");
                        String pcode = in.nextLine();
                        students.registerStudent(sid, pcode);
                        break;
                    case "4":
                        for (Programme p : programmes.getProgrammes())
                        {
                            System.out.println(p);
                        }
                        for (Student s : students.getStudents())
                        {
                            System.out.println(s);
                        }
                        break;
                    case "0":
                        repo.saveProgrammes(programmes);
                        repo.saveStudents(students);
                        System.out.println("Saved to " + folder);
                        running = false;
                        break;
                    default:
                        System.out.println("Unknown choice.");
                }
            }
            catch (IllegalArgumentException e)
            {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}