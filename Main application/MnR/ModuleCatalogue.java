package mnr;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

/** Stores course modules and the grades that students earn in them. */
public class ModuleCatalogue
{
    private final ArrayList<CourseModule> modules = new ArrayList<>();
    private final ArrayList<ModuleResult> results = new ArrayList<>();

    /**
     * Adds a module to the catalogue.
     * @param moduleCode the module code
     * @param title the module title
     * @param credits the number of credits
     * @return true if added, or false if the code is blank or already in use
     */
    public boolean addModule(String moduleCode, String title, int credits)
    {
        if (moduleCode == null || moduleCode.isBlank() || findModule(moduleCode) != null)
        {
            return false;
        }
        modules.add(new CourseModule(moduleCode.strip(), title, credits));
        return true;
    }

    private CourseModule findModule(String moduleCode)
    {
        if (moduleCode == null)
        {
            return null;
        }
        String code = moduleCode.strip();
        for (CourseModule module : modules)
        {
            if (module.getModuleCode().equalsIgnoreCase(code))
            {
                return module;
            }
        }
        return null;
    }

    /**
     * Records one grade for the given student, module, academic year and semester.
     * An existing grade for that combination is kept.
     * @param studentId the ID of the student selected by the caller
     * @param moduleCode the code of a module in this catalogue
     * @param academicYear the academic year, such as "2026/27"
     * @param semester the semester number, starting at 1
     * @param grade the grade earned, such as "B1"
     * @return true if recorded, or false for missing data, an unknown module,
     *         a nonpositive semester or a duplicate result
     */
    public boolean recordResult(String studentId, String moduleCode, String academicYear,
                                int semester, String grade)
    {
        CourseModule module = findModule(moduleCode);
        if (module == null || studentId == null || studentId.isBlank()
                || academicYear == null || academicYear.isBlank()
                || grade == null || grade.isBlank() || semester < 1)
        {
            return false;
        }

        String id = studentId.strip();
        String code = module.getModuleCode();
        String year = academicYear.strip();
        for (ModuleResult existing : results)
        {
            if (existing.getStudentId().equals(id) && existing.getModuleCode().equals(code)
                    && existing.getAcademicYear().equals(year) && existing.getSemester() == semester)
            {
                return false;
            }
        }

        ModuleResult result = new ModuleResult(id, code, year, semester, grade.strip());
        results.add(result);
        return true;
    }

    /**
     * Gets the recorded results for one student in the order they were added.
     * @param studentId the student's ID
     * @return a new list containing the matching results, possibly empty
     */
    public ArrayList<ModuleResult> getResultsForStudent(String studentId)
    {
        ArrayList<ModuleResult> matches = new ArrayList<>();
        if (studentId != null)
        {
            String id = studentId.strip();
            for (ModuleResult result : results)
            {
                if (result.getStudentId().equals(id))
                {
                    matches.add(result);
                }
            }
        }
        return matches;
    }

    /**
     * Saves the module code, title and credits of each module to a UTF-8 CSV file.
     * @param file the destination file in an existing directory
     * @throws IOException if the file cannot be written or replaced
     */
    public void saveModules(Path file) throws IOException
    {
        List<String> rows = new ArrayList<>();
        rows.add("moduleCode,title,credits");
        for (CourseModule module : modules)
        {
            rows.add(csvField(module.getModuleCode()) + ","
                    + csvField(module.getTitle()) + "," + module.getCredits());
        }
        writeCsv(file, rows);
    }

    /**
     * Writes all grades to a UTF-8 CSV file, preserving student IDs as text.
     * @param file the destination file in an existing directory
     * @throws IOException if the file cannot be written or replaced
     */
    public void saveResults(Path file) throws IOException
    {
        List<String> rows = new ArrayList<>();
        rows.add("studentId,moduleCode,academicYear,semester,grade");
        for (ModuleResult result : results)
        {
            rows.add(csvField(result.getStudentId()) + "," + csvField(result.getModuleCode())
                    + "," + csvField(result.getAcademicYear()) + "," + result.getSemester()
                    + "," + csvField(result.getGrade()));
        }
        writeCsv(file, rows);
    }

    private static void writeCsv(Path file, List<String> rows) throws IOException
    {
        Path destination = file.toAbsolutePath();
        Path temp = Files.createTempFile(destination.getParent(), "catalogue-", ".tmp");
        try
        {
            Files.write(temp, rows);
            // Replace the previous file only after all rows have been written.
            Files.move(temp, destination, StandardCopyOption.ATOMIC_MOVE,
                    StandardCopyOption.REPLACE_EXISTING);
        }
        finally
        {
            Files.deleteIfExists(temp);
        }
    }

    private static String csvField(String value)
    {
        if (value == null)
        {
            return "";
        }
        if (value.contains(",") || value.contains("\"") || value.contains("\n")
                || value.contains("\r"))
        {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }

    /**
     * Creates a fresh catalogue from a UTF-8 module CSV file.
     * @param file the file with the header moduleCode,title,credits
     * @return a catalogue containing the saved modules and no student results
     * @throws IOException if the file cannot be read or a record is invalid
     */
    public static ModuleCatalogue loadModules(Path file) throws IOException
    {
        ModuleCatalogue loaded = new ModuleCatalogue();
        try (BufferedReader reader = Files.newBufferedReader(file))
        {
            if (!List.of("moduleCode", "title", "credits").equals(readCsvRow(reader)))
            {
                throw new IOException("Expected CSV header: moduleCode,title,credits");
            }

            int recordNumber = 1;
            List<String> row;
            while ((row = readCsvRow(reader)) != null)
            {
                recordNumber++;
                if (row.size() != 3)
                {
                    throw new IOException("Expected three fields in record " + recordNumber);
                }
                int credits;
                try
                {
                    credits = Integer.parseInt(row.get(2).strip());
                }
                catch (NumberFormatException exception)
                {
                    throw new IOException("Invalid credits in record " + recordNumber, exception);
                }
                if (!loaded.addModule(row.get(0), row.get(1), credits))
                {
                    throw new IOException("Blank or duplicate module code in record " + recordNumber);
                }
            }
        }
        return loaded;
    }

    /**
     * Replaces the current results with the grades in a UTF-8 CSV file.
     * Load the modules first so the catalogue can check each module code.
     * If a record is invalid, the current results are preserved.
     * @param file the CSV with columns studentId,moduleCode,academicYear,semester,grade
     * @throws IOException if the file cannot be read or contains an invalid result
     */
    public void loadResults(Path file) throws IOException
    {
        ModuleCatalogue incoming = new ModuleCatalogue();
        incoming.modules.addAll(modules);
        try (BufferedReader reader = Files.newBufferedReader(file))
        {
            List<String> header = List.of("studentId", "moduleCode", "academicYear", "semester", "grade");
            if (!header.equals(readCsvRow(reader)))
            {
                throw new IOException("Expected CSV header: " + String.join(",", header));
            }

            int recordNumber = 1;
            List<String> row;
            while ((row = readCsvRow(reader)) != null)
            {
                recordNumber++;
                if (row.size() != 5)
                {
                    throw new IOException("Expected five fields in record " + recordNumber);
                }
                int semester;
                try
                {
                    semester = Integer.parseInt(row.get(3).strip());
                }
                catch (NumberFormatException exception)
                {
                    throw new IOException("Invalid semester in record " + recordNumber, exception);
                }
                if (!incoming.recordResult(row.get(0), row.get(1), row.get(2), semester, row.get(4)))
                {
                    throw new IOException("Incomplete, unknown-module or duplicate result, "
                            + "or invalid semester in record " + recordNumber);
                }
            }
        }
        results.clear();
        results.addAll(incoming.results);
    }

    // Match the quoting rules used by csvField, including line breaks inside titles.
    private static List<String> readCsvRow(BufferedReader reader) throws IOException
    {
        int next = reader.read();
        if (next == -1)
        {
            return null;
        }
        List<String> fields = new ArrayList<>();
        while (true)
        {
            StringBuilder field = new StringBuilder();
            if (next == '"')
            {
                while (true)
                {
                    next = reader.read();
                    if (next == -1)
                    {
                        throw new IOException("Unclosed quote in CSV field");
                    }
                    if (next == '"')
                    {
                        next = reader.read();
                        if (next != '"')
                        {
                            break;
                        }
                    }
                    field.append((char) next);
                }
            }
            else
            {
                while (next != ',' && next != '\n' && next != '\r' && next != -1)
                {
                    if (next == '"')
                    {
                        throw new IOException("Unexpected quote in CSV field");
                    }
                    field.append((char) next);
                    next = reader.read();
                }
            }

            fields.add(field.toString());
            if (next == '\r')
            {
                reader.mark(1);
                if (reader.read() != '\n')
                {
                    reader.reset();
                }
                return fields;
            }
            if (next == '\n' || next == -1)
            {
                return fields;
            }
            if (next != ',')
            {
                throw new IOException("Expected a comma or end of record after quoted field");
            }
            next = reader.read();
        }
    }

    /**
     * Demonstrates recording results and restoring the saved module catalogue.
     * @param args unused command-line arguments
     * @throws IOException if the demo CSV cannot be read or written
     */
    public static void main(String[] args) throws IOException
    {
        ModuleCatalogue catalogue = new ModuleCatalogue();
        System.out.println(catalogue.addModule("CS4013", "Programming", 6));
        System.out.println(catalogue.addModule("CS4013", "Programming", 6));

        System.out.println(catalogue.recordResult("00123456", "CS4013", "2026/27", 1, "B1"));
        System.out.println(catalogue.recordResult("00123457", "CS4013", "2026/27", 1, "A1"));
        System.out.println(catalogue.recordResult("00123456", "CS4013", "2026/27", 1, "C1"));
        System.out.println(catalogue.recordResult("00123456", "UNKNOWN", "2026/27", 1, "B1"));
        for (ModuleResult result : catalogue.getResultsForStudent("00123456"))
        {
            System.out.println(result.getStudentId() + " " + result.getModuleCode()
                    + " " + result.getGrade());
        }

        catalogue.addModule("TEST102", "Databases", 3);
        Path demoDirectory = Files.createDirectories(Path.of("csv-demo"));
        Path file = demoDirectory.resolve("modules.csv");
        if (Files.notExists(file))
        {
            catalogue.saveModules(file);
        }

        ModuleCatalogue restored = ModuleCatalogue.loadModules(file);
        System.out.println("Loaded " + restored.modules.size() + " modules from " + file);
        for (CourseModule module : restored.modules)
        {
            System.out.println(module.getModuleCode() + " | " + module.getTitle()
                    + " | " + module.getCredits());
        }

        Path gradesFile = demoDirectory.resolve("results.csv");
        if (Files.notExists(gradesFile))
        {
            // Seed the sample file only when its sample module exists.
            if (restored.findModule("CS4013") == null)
            {
                System.out.println("Add CS4013 to the demo modules to run the sample grades.");
                return;
            }
            catalogue.saveResults(gradesFile);
        }
        restored.loadResults(gradesFile);
        System.out.println("Loaded " + restored.results.size() + " results from " + gradesFile);
        for (ModuleResult result : restored.results)
        {
            System.out.println(result.getStudentId() + " | " + result.getModuleCode()
                    + " | " + result.getAcademicYear() + " | " + result.getSemester()
                    + " | " + result.getGrade());
        }
    }
}
