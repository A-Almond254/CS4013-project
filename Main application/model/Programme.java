package model;

/**
 * Represents a programme that students can register on.
 */
public class Programme
{
    private String code;
    private String programmeName;

    /**
     * Creates a programme.
     *
     * @param code the unique programme code
     * @param programmeName the programme's name
     * @throws IllegalArgumentException if the code or name is blank
     */
    public Programme(
            String code,
            String programmeName)
    {
        if (code == null || code.trim().isEmpty())
        {
            throw new IllegalArgumentException("Programme code must not be blank.");
        }
        if (programmeName == null || programmeName.trim().isEmpty())
        {
            throw new IllegalArgumentException("Programme name must not be blank.");
        }

        this.code = code.trim();
        this.programmeName = programmeName.trim();
    }

    /**
     * Returns the programme code.
     *
     * @return the unique programme code
     */
    public String getCode()
    {
        return code;
    }

    /**
     * Returns the programme name.
     *
     * @return the programme name
     */
    public String getProgrammeName()
    {
        return programmeName;
    }

    @Override
    public String toString()
    {
        return code + " | " + programmeName;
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
