package model;

public class Programme
{
    private String code;
    private String programmeName;

    public Programme(
            String code,
            String programmeName)
    {
        this.code = code;
        this.programmeName = programmeName;
    }

    public String getCode()
    {
        return code;
    }

    public String getProgrammeName()
    {
        return programmeName;
    }

    /*
     * TEAM INTEGRATION POINT
     *
     * Add:
     * duration
     * department
     * level
     * award type
     * QCA rules
     */
}