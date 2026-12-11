package registration;

/**
 * Outcome of an operation on the {@link RegistrationSystem}.
 * Every operation that changes data returns exactly one of these codes.
 */
public enum ResultCode {
    /** The operation completed. */
    SUCCESS("Operation completed successfully."),
    /** An ID, code or name is blank, or the capacity is not positive. */
    INVALID_INPUT("Invalid input: values must not be blank and capacity must be positive."),
    /** A student with this ID already exists. */
    DUPLICATE_STUDENT("A student with this ID already exists."),
    /** A course with this code already exists. */
    DUPLICATE_COURSE("A course with this code already exists."),
    /** No student has this ID. */
    STUDENT_NOT_FOUND("No student found with this ID."),
    /** No course has this code. */
    COURSE_NOT_FOUND("No course found with this code."),
    /** The student is already registered in the course. */
    ALREADY_REGISTERED("The student is already registered in this course."),
    /** The course has no remaining seats. */
    COURSE_FULL("The course has no remaining seats.");

    private final String message;

    ResultCode(final String message) {
        this.message = message;
    }

    /**
     * Returns the human-readable message for this code.
     *
     * @return the message text
     */
    public String getMessage() {
        return message;
    }
}
