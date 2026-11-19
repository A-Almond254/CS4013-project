public class Student {

    private String name;
    private String studentId;

    /** Creates a student with a name and student ID. */
    public Student(String name, String studentId) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Student name must not be blank."
            );
        }

        if (studentId == null || studentId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Student ID must not be blank."
            );
        }

        this.name = name.trim();
        this.studentId = studentId.trim();
    }

    /** Returns the student's name. */
    public String getName() {
        return name;
    }

    /**
     * Returns the student's ID.*/
    public String getStudentId() {
        return studentId;
    }

    /** Returns a readable description of the student. */
    @Override
    public String toString() {
        return studentId + " | " + name;
    }
}
