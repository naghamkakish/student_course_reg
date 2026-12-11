package registration;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Core logic of the Student Course Registration System.
 * This class never reads or prints anything, so it can be unit tested.
 * IDs, codes and names are trimmed before they are stored or compared.
 */
public class RegistrationSystem {
    private final Map<String, Student> students = new LinkedHashMap<>();
    private final Map<String, Course> courses = new LinkedHashMap<>();

    /**
     * Adds a new student (FR1).
     *
     * @param studentId the unique student ID
     * @param name the student's name
     * @return SUCCESS, INVALID_INPUT or DUPLICATE_STUDENT
     */
    public ResultCode addStudent(final String studentId, final String name) {
        if (isBlank(studentId) || isBlank(name)) {
            return ResultCode.INVALID_INPUT;
        }
        final String id = studentId.trim();
        if (students.containsKey(id)) {
            return ResultCode.DUPLICATE_STUDENT;
        }
        students.put(id, new Student(id, name.trim()));
        return ResultCode.SUCCESS;
    }

    /**
     * Adds a new course (FR2).
     *
     * @param courseCode the unique course code
     * @param title the course title
     * @param capacity the maximum number of students (must be positive)
     * @return SUCCESS, INVALID_INPUT or DUPLICATE_COURSE
     */
    public ResultCode addCourse(final String courseCode, final String title, final int capacity) {
        if (isBlank(courseCode) || isBlank(title) || capacity <= 0) {
            return ResultCode.INVALID_INPUT;
        }
        final String code = courseCode.trim();
        if (courses.containsKey(code)) {
            return ResultCode.DUPLICATE_COURSE;
        }
        courses.put(code, new Course(code, title.trim(), capacity));
        return ResultCode.SUCCESS;
    }

    /**
     * Registers a student in a course (FR4). Checks run in this order:
     * input, student exists, course exists, not already registered, not full.
     *
     * @param studentId the student's ID
     * @param courseCode the course code
     * @return the result of the first failing check, or SUCCESS
     */
    public ResultCode registerStudent(final String studentId, final String courseCode) {
        if (isBlank(studentId) || isBlank(courseCode)) {
            return ResultCode.INVALID_INPUT;
        }
        final Student student = students.get(studentId.trim());
        if (student == null) {
            return ResultCode.STUDENT_NOT_FOUND;
        }
        final Course course = courses.get(courseCode.trim());
        if (course == null) {
            return ResultCode.COURSE_NOT_FOUND;
        }
        if (course.isEnrolled(student.getStudentId())) {
            return ResultCode.ALREADY_REGISTERED;
        }
        if (course.isFull()) {
            return ResultCode.COURSE_FULL;
        }
        course.enroll(student);
        return ResultCode.SUCCESS;
    }

    /**
     * Returns the courses that still have at least one free seat (FR3).
     *
     * @return an unmodifiable list of available courses; empty if none
     */
    public List<Course> getAvailableCourses() {
        final List<Course> available = new ArrayList<>();
        for (Course course : courses.values()) {
            if (!course.isFull()) {
                available.add(course);
            }
        }
        return Collections.unmodifiableList(available);
    }

    /**
     * Returns the courses a student is registered in (FR5).
     *
     * @param studentId the student's ID
     * @return an empty Optional if the student does not exist; otherwise the
     *         list of courses, which is empty if the student has none
     */
    public Optional<List<Course>> getStudentCourses(final String studentId) {
        if (isBlank(studentId)) {
            return Optional.empty();
        }
        final String id = studentId.trim();
        if (!students.containsKey(id)) {
            return Optional.empty();
        }
        final List<Course> result = new ArrayList<>();
        for (Course course : courses.values()) {
            if (course.isEnrolled(id)) {
                result.add(course);
            }
        }
        return Optional.of(Collections.unmodifiableList(result));
    }

    private static boolean isBlank(final String value) {
        return value == null || value.trim().isEmpty();
    }
}
