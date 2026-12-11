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

    private static boolean isBlank(final String value) {
        return value == null || value.trim().isEmpty();
    }
}