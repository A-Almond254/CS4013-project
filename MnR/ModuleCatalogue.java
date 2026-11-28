import java.util.ArrayList;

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
     * Demonstrates adding modules and recording grades in this catalogue.
     * @param args unused command-line arguments
     */
    public static void main(String[] args)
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
    }
}
