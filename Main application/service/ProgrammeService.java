package service;

import java.util.ArrayList;
import java.util.List;

import model.Programme;

/**
 * Manages the programmes available in the student records system.
 * Programmes are stored in memory and identified by their unique code.
 */
public class ProgrammeService
{
    /** All programmes currently held by the system. */
    private final List<Programme> programmes = new ArrayList<>();

    /**
     * Adds a programme to the system.
     *
     * @param programme the programme to add
     * @throws IllegalArgumentException if the programme is null, its code is
     *         blank, or a programme with the same code already exists
     */
    public void addProgramme(Programme programme)
    {
        if (programme == null)
        {
            throw new IllegalArgumentException("Programme must not be null.");
        }
        if (programme.getCode() == null || programme.getCode().trim().isEmpty())
        {
            throw new IllegalArgumentException("Programme code must not be blank.");
        }
        if (findByCode(programme.getCode()) != null)
        {
            throw new IllegalArgumentException(
                    "Duplicate programme code: " + programme.getCode());
        }
        programmes.add(programme);
    }

    /**
     * Finds a programme using its code. The match is case-sensitive.
     *
     * @param code the programme code to look for
     * @return the matching programme, or {@code null} if none exists
     */
    public Programme findByCode(String code)
    {
        for (Programme p : programmes)
        {
            if (p.getCode().equals(code))
            {
                return p;
            }
        }
        return null;
    }

    /**
     * Returns all programmes in the system.
     *
     * @return the list of programmes
     */
    public List<Programme> getProgrammes()
    {
        return programmes;
    }
}