import java.util.Objects;

/** Immutable student details a blank programme code means not registered. */
public final class Student {
    private final String id;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String programmeCode;

    /** Creates an unregistered student IDs are strings to preserve leading zeros. */
    public Student(String id, String firstName, String lastName, String email) {
        this(id, firstName, lastName, email, "");
    }

    private Student(String id, String firstName, String lastName, String email,
                    String programmeCode) {
        this.id = required(id, "Student ID");
        this.firstName = required(firstName, "First name");
        this.lastName = required(lastName, "Last name");
        this.email = required(email, "Email");
        if (!this.email.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")) { /** The regex in this line was given by GenAI. */
            throw new IllegalArgumentException("Email must contain a name, @ and domain.");
        }
        this.programmeCode = Objects.requireNonNull(programmeCode).trim();
    }

    static String required(String value, String label) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(label + " must not be blank.");
        }
        String result = value.trim();
        if (result.contains("\n") || result.contains("\r")) {
            throw new IllegalArgumentException(label + " must be on one line.");
        }
        return result;
    }

    Student registeredOn(String code) {
        return new Student(id, firstName, lastName, email, required(code, "Programme code"));
    }

    /** Returns the unique student ID. */
    public String getId() { return id; }
    /** Returns the first name. */
    public String getFirstName() { return firstName; }
    /** Returns the sirname. */
    public String getLastName() { return lastName; }
    /** Returns the email address. */
    public String getEmail() { return email; }
    /** Returns the programme code or an empty string when unregistered. */
    public String getProgrammeCode() { return programmeCode; }
    @Override public String toString() {
        return id + " | " + firstName + " " + lastName + " | " + email + " | "
            + (programmeCode.isEmpty() ? "Unregistered" : programmeCode);
    }
}
