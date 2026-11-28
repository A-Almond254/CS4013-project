package model;

public class Faculty extends Person
{
    public Faculty(String id, String name)
    {
        super(id, name);
    }

    @Override
    public String getRole()
    {
        return "Faculty";
    }

    /*
     * TEAM INTEGRATION POINT
     *
     * Faculty permissions:
     * - Enter grades
     * - View transcripts
     * - Access exam boards
     */
}