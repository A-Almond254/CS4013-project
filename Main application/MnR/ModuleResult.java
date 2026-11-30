package mnr;


/** Represents one student's grade in a module for a given academic year and semester. */
public class ModuleResult
{
    private final String academicYear;
    private final int semester;
    private final String studentId;
    private final String moduleCode;
    private final String grade;

    /**
     * Creates a result for one student in one module.
     *
     * @param studentId the student's ID
     * @param moduleCode the module code
     * @param academicYear the academic year, such as "2026/27"
     * @param semester the semester number
     * @param grade the grade earned, such as "B1"
     */
    public ModuleResult(String studentId, String moduleCode, String academicYear,
                        int semester, String grade)
    {
        this.academicYear = academicYear;
        this.semester = semester;
        this.studentId = studentId;
        this.moduleCode = moduleCode;
        this.grade = grade;
    }

    /**
     * Gets the academic year for this result.
     * @return the academic year
     */
    public String getAcademicYear()
    {
        return academicYear;
    }

    /**
     * Gets the semester in which the grade was earned.
     * @return the semester number
     */
    public int getSemester()
    {
        return semester;
    }

    /**
     * Identifies the student who earned the grade.
     * @return the student's ID
     */
    public String getStudentId()
    {
        return studentId;
    }

    /**
     * Identifies the module this result belongs to.
     * @return the module code
     */
    public String getModuleCode()
    {
        return moduleCode;
    }

    /**
     * Gets the grade earned by the student.
     * @return the grade
     */
    public String getGrade()
    {
        return grade;
    }
}