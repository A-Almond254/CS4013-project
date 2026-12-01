
package mnr;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

import model.Student;
import service.ProgrammeService;
import service.StudentService;
import service.CsvRepository;

public class CommandLineApp
{
    private static Scanner input = new Scanner(System.in);

    private static StudentService studentService;
    private static ModuleCatalogue moduleCatalogue;

    public static void main(String[] args)
    {
        ProgrammeService programmeService = new ProgrammeService();

        studentService = new StudentService(programmeService);

        CsvRepository repository = new CsvRepository("csv-demo");

        try
        {
            repository.loadProgrammes(programmeService);

            repository.loadStudents(studentService, programmeService);

            moduleCatalogue = ModuleCatalogue.loadModules(
                    Path.of("csv-demo", "modules.csv"));

            moduleCatalogue.loadResults(
                    Path.of("csv-demo", "results.csv"));
        }
        catch (IOException e)
        {
            System.out.println("Error loading files: " + e.getMessage());
            return;
        }

        displayMenu();
    }

    public static void displayMenu()
    {
        boolean running = true;

        while (running)
        {
            System.out.println("\n================================");
            System.out.println("    UL STUDENT RECORDS SYSTEM");
            System.out.println("================================");
            System.out.println("1. View all students");
            System.out.println("2. Search for a student");
            System.out.println("3. Generate student transcript");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            String choice = input.nextLine();

            switch (choice)
            {
                case "1":
                    viewStudents();
                    break;

                case "2":
                    searchStudent();
                    break;

                case "3":
                    generateTranscript();
                    break;

                case "4":
                    running = false;
                    System.out.println("Thank you for using the system.");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void viewStudents()
    {
        System.out.println("\nREGISTERED STUDENTS");

        List<Student> students = studentService.getStudents();

        for (Student student : students)
        {
            System.out.println(student);
        }
    }

    private static void searchStudent()
    {
        System.out.print("\nEnter student ID: ");

        String id = input.nextLine();

        Student student = studentService.findById(id);

        if (student == null)
        {
            System.out.println("Student not found.");
        }
        else
        {
            System.out.println("\nStudent found:");
            System.out.println("ID: " + student.getId());
            System.out.println("Name: " + student.getName());

            if (student.getProgramme() != null)
            {
                System.out.println("Programme: "
                        + student.getProgramme().getProgrammeName());
            }
        }
    }

    private static void generateTranscript()
    {
        System.out.print("\nEnter student ID: ");

        String id = input.nextLine();

        Student student = studentService.findById(id);

        if (student == null)
        {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("\n====================================");
        System.out.println("         STUDENT TRANSCRIPT");
        System.out.println("====================================");

        System.out.println("Student ID: " + student.getId());
        System.out.println("Student Name: " + student.getName());

        if (student.getProgramme() != null)
        {
            System.out.println("Programme: "
                    + student.getProgramme().getProgrammeName());
        }
        else
        {
            System.out.println("Programme: Not registered");
        }

        System.out.println("\nMODULE RESULTS");
        System.out.println("------------------------------------");

        List<ModuleResult> results =
                moduleCatalogue.getResultsForStudent(id);

        if (results.isEmpty())
        {
            System.out.println("No module results available.");
        }
        else
        {
            for (ModuleResult result : results)
            {
                System.out.println("Academic Year: "
                        + result.getAcademicYear());

                System.out.println("Semester: "
                        + result.getSemester());

                System.out.println("Module Code: "
                        + result.getModuleCode());

                System.out.println("Grade: "
                        + result.getGrade());

                System.out.println("------------------------------------");
            }
        }

        System.out.println("QCA: Awaiting Part 3 integration");
        System.out.println("Progression: Awaiting Part 3 integration");
        System.out.println("====================================");
    }
}
