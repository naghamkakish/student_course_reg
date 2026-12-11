package registration;

/** A student with a unique ID and a name. */
public class Student {
    private final String studentId;
    private final String name;

    /**
     * Creates a student.
     *
     * @param studentId the unique student ID
     * @param name the student's name
     */
    public Student(final String studentId, final String name) {
        this.studentId = studentId;
        this.name = name;
    }

    /**
     * Returns the student ID.
     *
     * @return the student ID
     */
    public String getStudentId() {
        return studentId;
    }

    /**
     * Returns the student's name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return studentId + " - " + name;
    }
}
