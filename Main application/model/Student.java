package model;

/**
 * Represents a student in the records system.
 * A student has an ID and name (inherited from {@link Person}),
 * an optional email address and an optional programme registration.
 */
public class Student extends Person
{
    private Programme programme;
    private String email = "";

    /**
     * Creates a student.
     *
     * @param id the student ID, kept as text to preserve leading zeros
     * @param name the student's full name
     * @param programme the student's programme, or {@code null} if not
     *        yet registered
     * @throws IllegalArgumentException if the ID or name is blank
     */
    public Student(
            String id,
            String name,
            Programme programme)
    {
        super(id, name);

        if (id == null || id.trim().isEmpty())
        {
            throw new IllegalArgumentException("Student ID must not be blank.");
        }
        if (name == null || name.trim().isEmpty())
        {
            throw new IllegalArgumentException("Student name must not be blank.");
        }

        this.programme = programme;
    }

    /**
     * Returns the student's programme.
     *
     * @return the programme, or {@code null} if not registered
     */
    public Programme getProgramme()
    {
        return programme;
    }

    /**
     * Registers this student on a programme.
     *
     * @param programme the programme to register on
     * @throws IllegalArgumentException if the programme is null or the
     *         student is already registered
     */
    public void registerOn(Programme programme)
    {
        if (programme == null)
        {
            throw new IllegalArgumentException("Programme must not be null.");
        }
        if (this.programme != null)
        {
            throw new IllegalArgumentException(
                    "Student is already registered on " + this.programme.getCode());
        }
        this.programme = programme;
    }

    /**
     * Returns the student's email address.
     *
     * @return the email, or an empty string if none has been set
     */
    public String getEmail()
    {
        return email;
    }

    /**
     * Sets the student's email address after a basic format check.
     *
     * @param email the email address
     * @throws IllegalArgumentException if the email is not in a basic
     *         valid format
     */
    public void setEmail(String email)
    {
        if (email == null)
        {
            throw new IllegalArgumentException("Email must not be null.");
        }
        String trimmed = email.trim();
        // The regex in this line was given by GenAI.
        // Basic format check only; it does not verify the address exists.
        if (!trimmed.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+"))
        {
            throw new IllegalArgumentException(
                    "Email must contain a name, @ and domain.");
        }
        this.email = trimmed;
    }

    @Override
    public String getRole()
    {
        return "Student";
    }

    @Override
    public String toString()
    {
        return getId() + " | " + getName() + " | "
                + (programme == null ? "Unregistered" : programme.getCode());
    }

    /*
     * TEAM INTEGRATION POINT
     *
     * Add:
     *
     * progression status
     * current year
     * current semester
     * transcript
     * module results
     */
}
