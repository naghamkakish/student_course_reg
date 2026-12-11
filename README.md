# Student Course Registration System

A small command-line application (Java 17) for managing students, courses and course registrations.
Built for the Software Development Tools project, Part 4.

**Team:** Nagham Kakish, Mahmoud Elsouqi, Emad Almajali (add the other members here)

## Features

1. Add a student (unique ID, non-blank name)
2. Add a course (unique code, non-blank title, positive capacity)
3. Display available courses (only courses with free seats)
4. Register a student in a course
5. Display a student's registered courses

Every operation returns a `ResultCode` (for example `COURSE_FULL`), so failures are explained and never crash the program.

## Project structure

```
src/main/java/registration/
  ResultCode.java          result codes and messages
  Student.java             student model
  Course.java              course model (stores the enrollments)
  RegistrationSystem.java  all business logic, no input/output
  Main.java                command-line menu
docs/class-diagram.puml    UML class diagram (PlantUML source)
docs/GIT_WORKFLOW.md       branch and pull request plan
```

## Build and run

With Maven:

```
mvn compile
java -cp target/classes registration.Main
```

Without Maven:

```
javac -d out src/main/java/registration/*.java
java -cp out registration.Main
```

## Documentation

- Requirements and UML: see Part 3 document and `docs/class-diagram.puml`
- Git workflow: `docs/GIT_WORKFLOW.md`
