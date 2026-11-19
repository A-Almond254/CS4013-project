public class Student {

    private String name;

    /** Creates a student with the given name */
    public Student(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Student name must not be blank."
            );
        }

        this.name = name.trim();
    }

    /** Returns the student's name.*/
    public String getName() {
        return name;
    }

    /** Returns a readable description of the student.*/
    @Override
    public String toString() {
        return name;
    }
}
