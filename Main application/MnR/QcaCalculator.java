package mnr;



import java.util.List;
import java.util.Map;

/**
 * Calculates semester and overall QCA.
 * Uses the UL grade point scale.
 */
public class QcaCalculator
{
    /**
     * Returns the quality point value for a grade.
     */
    public static double getGradePoints(String grade)
    {
        switch (grade.toUpperCase())
        {
            case "A1": return 4.0;
            case "A2": return 3.6;
            case "B1": return 3.2;
            case "B2": return 3.0;
            case "B3": return 2.8;
            case "C1": return 2.6;
            case "C2": return 2.4;
            case "C3": return 2.0;
            case "D1": return 1.6;
            case "D2": return 1.2;
            case "F": return 0.0;
            default:
                throw new IllegalArgumentException(
                    "Invalid grade: " + grade);
        }
    }

    /**
     * Calculates QCA using module credits.
     */
    public static double calculateQCA(
            List<ModuleResult> results,
            Map<String, Integer> moduleCredits)
    {
        double totalPoints = 0;
        int totalCredits = 0;

        for (ModuleResult result : results)
        {
            Integer credits =
                moduleCredits.get(result.getModuleCode());

            if (credits == null || credits <= 0)
            {
                throw new IllegalArgumentException(
                    "Missing module credits: "
                    + result.getModuleCode());
            }

            double points =
                getGradePoints(result.getGrade());

            totalPoints += points * credits;
            totalCredits += credits;
        }

        if (totalCredits == 0)
        {
            return 0.0;
        }

        return totalPoints / totalCredits;
    }

    /**
     * Calculates QCA for one semester.
     */
    public static double calculateSemesterQCA(
            ModuleCatalogue catalogue,
            String studentId,
            String year,
            int semester,
            Map<String, Integer> moduleCredits)
    {
        List<ModuleResult> allResults =
            catalogue.getResultsForStudent(studentId);

        List<ModuleResult> semesterResults =
            new java.util.ArrayList<>();

        for (ModuleResult result : allResults)
        {
            if (result.getAcademicYear().equals(year)
                && result.getSemester() == semester)
            {
                semesterResults.add(result);
            }
        }

        return calculateQCA(semesterResults, moduleCredits);
    }

    /**
     * Calculates overall QCA for all recorded results.
     */
    public static double calculateOverallQCA(
            ModuleCatalogue catalogue,
            String studentId,
            Map<String, Integer> moduleCredits)
    {
        return calculateQCA(
            catalogue.getResultsForStudent(studentId),
            moduleCredits);
    }

    /**
     * Checks the cumulative QCA threshold.
     * This does not replace a full examination-board decision.
     */
    public static String getProgressionStatus(double qca)
    {
        if (qca >= 2.00)
        {
            return "Meets the 2.00 QCA threshold";
        }

        return "Below the 2.00 QCA threshold";
    }

    /**
     * Simple manually worked test.
     */
    public static void main(String[] args)
    {
        ModuleCatalogue catalogue = new ModuleCatalogue();

        catalogue.addModule("TEST1", "Programming", 6);
        catalogue.addModule("TEST2", "Mathematics", 3);

        catalogue.recordResult(
            "12345678", "TEST1", "2026/27", 1, "B1");

        catalogue.recordResult(
            "12345678", "TEST2", "2026/27", 1, "A1");

        Map<String, Integer> credits = new java.util.HashMap<>();
        credits.put("TEST1", 6);
        credits.put("TEST2", 3);

        double qca = calculateSemesterQCA(
            catalogue, "12345678", "2026/27", 1, credits);

        System.out.println("Semester QCA: " + qca);
        System.out.println("Overall QCA: "
            + calculateOverallQCA(catalogue, "12345678", credits));

        System.out.println("Progression: "
            + getProgressionStatus(qca));

        if (Math.abs(qca - 3.4666667) < 0.001)
        {
            System.out.println("TEST PASSED");
        }
        else
        {
            System.out.println("TEST FAILED");
        }
    }
}
