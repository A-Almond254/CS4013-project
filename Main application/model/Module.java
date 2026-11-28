package model;

public class Module
{
    private String code;
    private String title;
    private int credits;

    public Module(
            String code,
            String title,
            int credits)
    {
        this.code = code;
        this.title = title;
        this.credits = credits;
    }

    public String getCode()
    {
        return code;
    }

    public String getTitle()
    {
        return title;
    }

    public int getCredits()
    {
        return credits;
    }

    /*
     * TEAM INTEGRATION POINT
     *
     * Add:
     * semester
     * lecturer
     * department
     * prerequisite modules
     */
}