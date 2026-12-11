package registration;

import java.util.ArrayList;
import java.util.List;

/**
 * A course with a limited number of seats.
 * The course is the single place where enrollments are stored.
 */
public class Course {
    private final String courseCode;
    private final String title;
    private final int capacity;
    private final List<Student> enrolledStudents = new ArrayList<>();

    /**
     * Creates a course.
     *
     * @param courseCode the unique course code
     * @param title the course title
     * @param capacity the maximum number of students
     */
    public Course(final String courseCode, final String title, final int capacity) {
        this.courseCode = courseCode;
        this.title = title;
        this.capacity = capacity;
    }

    /**
     * Returns the course code.
     *
     * @return the course code
     */
    public String getCourseCode() {
        return courseCode;
    }

    /**
     * Returns the course title.
     *
     * @return the title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns the maximum number of students.
     *
     * @return the capacity
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Returns how many students are enrolled.
     *
     * @return the enrollment count
     */
    public int getEnrolledCount() {
        return enrolledStudents.size();
    }

    /**
     * Returns how many seats are still free.
     *
     * @return the remaining seats
     */
    public int getAvailableSeats() {
        return capacity - enrolledStudents.size();
    }

    /**
     * Tells whether the course has no free seats.
     *
     * @return true if the course is full
     */
    public boolean isFull() {
        return getAvailableSeats() <= 0;
    }

    /**
     * Tells whether a student is enrolled in this course.
     *
     * @param studentId the student ID to look for
     * @return true if a student with this ID is enrolled
     */
    public boolean isEnrolled(final String studentId) {
        for (Student student : enrolledStudents) {
            if (student.getStudentId().equals(studentId)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Enrolls a student. The caller must check capacity and duplicates first
     * (see {@link RegistrationSystem#registerStudent(String, String)}).
     *
     * @param student the student to enroll
     */
    public void enroll(final Student student) {
        enrolledStudents.add(student);
    }

    @Override
    public String toString() {
        return courseCode + " - " + title;
    }
}
