//** Represents a university module. */
public class CourseModule
{
    private String moduleCode;
    private String title;
    private int credits;

    /**
     * Creates a module with the given code, title, and credits.
     *
     * @param moduleCode the module code
     * @param title the module title
     * @param credits the number of credits for this module
     */
    public CourseModule(String moduleCode, String title, int credits)
    {
        this.moduleCode = moduleCode;
        this.title = title;
        this.credits = credits;
    }

    /**
     * Gets the stored module title.
     * @return the module title
     */
    public String getTitle()
    {
        return title;
    }
}