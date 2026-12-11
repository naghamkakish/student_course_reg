# Student Course Registration System – Demo Script

## Demonstration Steps

1. Select option 1 to add a student:
   - Student ID: S1
   - Student Name: Ali
   - **Expected / Actual Output:** `SUCCESS: Operation completed successfully.`

2. Select option 1 again to add the same student (`S1`).
   - **Expected / Actual Output:** `DUPLICATE_STUDENT: A student with this ID already exists.`

3. Select option 2 to add a course:
   - Course ID: CS101
   - Course Title: Intro
   - Capacity: 1
   - **Expected / Actual Output:** `SUCCESS: Operation completed successfully.`

4. Select option 4 to register student `S1` in course `CS101`.
   - **Expected / Actual Output:** `SUCCESS: Operation completed successfully.`

5. Select option 4 again to register student `S1` in `CS101`.
   - **Expected / Actual Output:** `ALREADY_REGISTERED: Student is already registered in this course.`

6. Select option 3 to display available courses.
   - **Expected / Actual Output:** `No available courses.`

7. Select option 5 to display courses for:
   - Student `S1` → **Expected / Actual Output:** `CS101 - Intro`
   - Student `S9` → **Expected / Actual Output:** `Student not found.`