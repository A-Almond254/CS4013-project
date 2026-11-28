package model;

public class Student extends Person
{
    private Programme programme;

    public Student(
            String id,
            String name,
            Programme programme)
    {
        super(id, name);

        this.programme = programme;
    }

    public Programme getProgramme()
    {
        return programme;
    }

    @Override
    public String getRole()
    {
        return "Student";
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